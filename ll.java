 class LL{
    Node head;
    private  int size;

    LL(){
        this.size=0;
    }

    class Node{
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
            size++;
        }
    }
    // add first 
     public void addFirst(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
     }

     // add last 
     public void addlast(String data){
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;

     }
   
public void printList() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    Node currNode = head;
    while (currNode != null) {
        System.out.print(currNode.data + " -> ");
        currNode = currNode.next;
    }
    System.out.println("NULL");
}
//delete first
public void deletefirst(){
    if(head == null){
        System.out.println("this is empath");
        return;

    }
    size--;
    head =head.next;
}

public void deletelast(){
    if (head == null) {
        System.out.println("This is empaty ");
        return;
        
    }
    size--;
    if (head.next == null) {
        head= null;
        return;
    }

    Node secondlast = head;
    Node lastNode = head.next;
    while(lastNode.next != null){
        lastNode = lastNode.next;
        secondlast = secondlast.next;
    }

    secondlast.next = null;
}
public int listsize(){
    return size;

}



    public static void main(String[] args) {
        LL list = new LL();
        list.addFirst("a");
        list.addFirst("is");
        list.printList();
        list.addlast("list");
        list.addFirst("this");
     
        list.printList();


        list.deletefirst();
        list.printList();
        list.deletelast();
        list.printList();
        System.out.println(list.listsize());
    }
    
}
