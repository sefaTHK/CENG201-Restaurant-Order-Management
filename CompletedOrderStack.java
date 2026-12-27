public class CompletedOrderStack {
    private class Node {
        CompletedOrderRecord data;
        Node next;

        Node(CompletedOrderRecord data){
            this.data = data;
            this.next = null;
        }
    }
    private Node top;

    public void push(CompletedOrderRecord record) {

        Node newNode = new Node(record);
        // her yeni düğüm stackin en üstüne taşınır
        newNode.next = top;
        top = newNode;
    }

    public CompletedOrderRecord pop() {

        if (top == null) {
            return null;    // top datasını silmek (pop)
        }
        CompletedOrderRecord removed = top.data;
        top = top.next;

        return removed;
    }
    public CompletedOrderRecord peek() {

        if (top == null) {     //peek gösteriyoruz top datasını ,değiştirme işlemi yapılmıyor
            return null;
        }
        return top.data;
    }
    public void printStack() {

        Node current = top;

        while (current != null) {
            System.out.println("Order ID: " + current.data.getOrderId());
            System.out.println("Customer: " + current.data.getCustomerName());
            System.out.println("Completion Time: " + current.data.getCompletionTime());
            System.out.println("----------------------");

            current = current.next;
        }
    }
}
