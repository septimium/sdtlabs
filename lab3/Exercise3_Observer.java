package lab3;

import java.util.*;

interface Observer {
    void update(String userName, String status);
}

interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers(String status);
}

class User implements Subject, Observer {
    private String name;
    private List<Observer> followers = new ArrayList<>();
    private Random random = new Random();

    private static final String[] STATUSES = {
            "made omelette, looks delicious",
            "just finished a great workout!",
            "watching my favorite show",
            "coding some awesome stuff",
            "enjoying a cup of coffee",
            "reading an interesting book"
    };

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void attach(Observer observer) {
        followers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        followers.remove(observer);
    }

    @Override
    public void notifyObservers(String status) {
        for (Observer follower : followers) {
            follower.update(name, status);
        }
    }

    public void postStatus(String status) {
        System.out.println(name + " posted: '" + status + "'");
        notifyObservers(status);
    }

    public void postRandomStatus() {
        String status = STATUSES[random.nextInt(STATUSES.length)];
        postStatus(status);
    }

    @Override
    public void update(String userName, String status) {
        System.out.println(name + " was notified that " + userName +
                " posted the status '" + status + "'");
    }

    public void follow(User user) {
        user.attach(this);
    }
}

public class Exercise3_Observer {
    public static void main(String[] args) throws InterruptedException {
        User user1 = new User("User12");
        User user2 = new User("User45");
        User user3 = new User("User78");
        User user4 = new User("User23");
        User user5 = new User("User91");

        user2.follow(user1);
        user3.follow(user1);
        user4.follow(user1);

        user1.follow(user2);
        user5.follow(user2);

        user2.follow(user3);
        user5.follow(user3);

        List<User> users = Arrays.asList(user1, user2, user3, user4, user5);
        Random random = new Random();

        System.out.println("=== Social Network Activity ===\n");

        for (int i = 0; i < 8; i++) {
            User randomUser = users.get(random.nextInt(users.size()));
            randomUser.postRandomStatus();
            System.out.println();
            Thread.sleep(1000);
        }
    }
}