public class FoodQueue {

        private class Node {
            FoodRequest data;                   //Queue yapısı FIFO
            Node next;

            Node(FoodRequest data) {
                this.data = data;
                this.next = null;
            }
        }

        private Node front;
        private Node rear;
        private int size;

        public void enqueue(FoodRequest request){

            Node newNode = new Node(request);
            if (rear == null){
                front =newNode;
                rear = newNode;
            }  else {
                rear.next = newNode;
                rear=newNode;
            }
            size++;

        }
    public FoodRequest dequeue() {

        if (front == null) {
            return null;
        }

        FoodRequest removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;

        return removed;

    }
    public int size() {
            return size;
    }

    public void printQueue() {

        Node current = front;

        while (current != null) {
            System.out.println("Order ID: " + current.data.getOrderId());
            System.out.println("Food Request Count: " + current.data.getFoodRequestCount());
            System.out.println("----------------------");

            current = current.next;
        }
    }
}
