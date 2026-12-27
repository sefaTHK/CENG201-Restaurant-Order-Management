public class OrderList {
    private class Node {
        Order data;
        Node next;

        Node ( Order data) {
            this.data=data;
            this.next=null;
        }
    }
    private Node head;

    public void addOrder( Order order){
        Node newNode = new Node(order);

        if (head == null) {
            head =newNode;
        } else {
            Node current = head ;

            while (current.next!= null){      // son node'a ilerliyoruz
                current = current.next;
            }
            current.next = newNode;
        }
    }
    public void removeOrder(int id){

        if (head== null){
            return;
        }

        if (head.data.getOrderId() == id) {
            head= head.next;
            return;
        }

        Node current = head;

        while (current.next != null && current.next.data.getOrderId()!= id) {
            current = current.next;
        }

        if(current.next != null){
            current.next=current.next.next;
        }

    }
    public Order findOrder(int id){       // genel olarak siparişi bulmaya çalışısıyoruz
        Node current = head;

        while (current !=null) {

            if (current.data.getOrderId() == id) {
                return  current.data;
            }
            current = current.next;
        }
        return null;
    }
      public void printList () {

        Node current = head ;

         while (current!= null) {
             System.out.println("Order ID: " + current.data.getOrderId());
             System.out.println("Customer: " + current.data.getCustomerName());
             System.out.println("Table: " + current.data.getTableNumber());
             System.out.println("Item Count: " + current.data.getItemCount());

             System.out.println("--------------------");
             current=current.next;


         }
      }

      public void sortByWaitingTime() {
        if (head == null || head.next == null) {
            return;
        }
                                   //Bubble sort algoritması (listenin başından başlayarak yan yana iki elemanı karşılaştırıyor eğer sıralama yanlışsa yerlerini değiştiriyor
        boolean swapped;

        do {
            swapped = false;
            Node current = head;

            while (current.next != null) {
                if (current.data.getOrderTime() > current.next.data.getOrderTime()) {
                    Order temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;

                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);
    }







}
