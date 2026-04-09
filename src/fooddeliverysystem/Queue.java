package fooddeliverysystem;

import javax.swing.JOptionPane;

public class Queue {

    private int front, rear, size, capacity;
    private Order[] order;

    public Queue() {
        this.capacity = 10;
        this.front = 0;
        this.rear = -1;
        this.size = 0;
        order = new Order[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enqueue(Order newOrder) {
        if (!isFull()) {
            rear = (rear + 1) % capacity;
            order[rear] = newOrder;
            size++;
            JOptionPane.showMessageDialog(null, "Order added.", "Order", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public int dequeue() {
        if (!isEmpty()) {
            int firstOrderID = order[front].getOrderID();
            front = (front + 1) % capacity;
            size--;
            return firstOrderID;
        }
        return 0;
    }

    public String displayQueue() {
        String list = "";
        if (!isEmpty()) {
            StringBuilder orderList = new StringBuilder();
            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                orderList.append(order[index].toString()).append("\n");
            }
            list = orderList.toString();
        }
        return list;
    }
}