import java.util.LinkedList;
public class Queue<T> {
    // data attributes
    protected LinkedList<T> list;
    // constructor
    public Queue() { list = new LinkedList<>();}
    // method to check if the queue is empty
    public boolean isEmpty() { return list.isEmpty(); }
    // method to get the size of the queue
    public int size() { return list.size(); }
    // method to add an element to the queue
    public void enqueue(T element) { list.addLast(element); }
    // method to remove and return the front element from the queue
    public T dequeue() { return list.removeFirst(); }
    // method to get the front element of the queue without removing it
    public T front() { return list.getFirst(); }
    // method to get the rear element of the queue without removing it
    public T rear() { return list.getLast(); }
    // method to display all element
    public void display() {
        if (list.isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            for (T element : list) {
                System.out.println(element);
            }
        }
    }
}
