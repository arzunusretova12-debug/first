public class Linkedlist {
    public class Node{
        private Object obj;
        private Node priv;
        private Node next;
        public Node(Object obj){
            this.obj=obj;
        }
    }
    public Node start=new Node(null);
   public  Node current=start;
    public void add(Object obj){
        Node newnode=new Node(obj);
        current.next=newnode;
        current.priv=current;
        current=newnode;
    }
}
