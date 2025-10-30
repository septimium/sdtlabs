package lab1;

class LoggingDecorator implements MyList {
    private final MyList decoratedList;

    public LoggingDecorator(MyList decoratedList) {
        this.decoratedList = decoratedList;
    }

    @Override
    public void add(int element) {
        decoratedList.add(element);
        System.out.println(element + " was added to the list");
    }

    @Override
    public int get(int index) {
        return decoratedList.get(index);
    }
}



public class DecoratorPatternExercise {
    public static void main(String[] args) {
        MyList arrayList = MyList.getList(ListType.Array);
        LoggingDecorator loggedList = new LoggingDecorator(arrayList);
        loggedList.add(5);
        loggedList.add(10);
        System.out.println("Element at index 1: " + loggedList.get(1));
        MyList linkedList = MyList.getList(ListType.LinkedList);
        LoggingDecorator loggedLinkedList = new LoggingDecorator(linkedList);
        loggedLinkedList.add(15);
    }
}