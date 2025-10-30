package lab3;

import java.util.concurrent.*;
import java.util.*;

class ConnectionFactory {
    private static ConnectionFactory instance;
    private static final int MAX_CONNECTIONS = 5;
    private int connectionCount = 0;
    private ConnectionFactory() {}

    public static synchronized ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public synchronized DBConnection createConnection() {
        if (connectionCount < MAX_CONNECTIONS) {
            return new DBConnection(++connectionCount);
        }
        return null;
    }
}

class DBConnection {
    private final int id;

    public DBConnection(int id) {
        this.id = id;
    }

    public void acquire(int clientId) {
        System.out.println("Connection " + id + " was acquired by client " + clientId);
    }

    public void release(int clientId) {
        System.out.println("Connection " + id + " was released by client " + clientId);
    }

}

class DBConnectionPool {
    private final Queue<DBConnection> availableConnections = new LinkedList<>();
    private final Set<DBConnection> inUseConnections = new HashSet<>();

    public DBConnectionPool() {
        for (int i = 0; i < 5; i++) {
            ConnectionFactory factory = ConnectionFactory.getInstance();
            DBConnection conn = factory.createConnection();
            if (conn != null) {
                availableConnections.offer(conn);
            }
        }
    }

    public synchronized DBConnection acquireConnection(int clientId) throws InterruptedException {
        while (availableConnections.isEmpty()) {
            System.out.println("Client " + clientId + " is waiting for a connection...");
            wait();
        }

        DBConnection conn = availableConnections.poll();
        inUseConnections.add(conn);
        conn.acquire(clientId);
        return conn;
    }

    public synchronized void releaseConnection(DBConnection conn, int clientId) {
        if (inUseConnections.remove(conn)) {
            conn.release(clientId);
            availableConnections.offer(conn);
            notifyAll();
        }
    }
}

class Client implements Runnable {
    private final int clientId;
    private final DBConnectionPool pool;

    public Client(int clientId, DBConnectionPool pool) {
        this.clientId = clientId;
        this.pool = pool;
    }

    @Override
    public void run() {
        try {
            DBConnection conn = pool.acquireConnection(clientId);
            Thread.sleep((long)(Math.random() * 2000));
            pool.releaseConnection(conn, clientId);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Exercise1_ObjectPool {
    public static void main(String[] args) throws InterruptedException {
        DBConnectionPool pool = new DBConnectionPool();
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 10; i++) {
            executor.submit(new Client(i, pool));
        }

        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);
    }
}