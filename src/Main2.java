import java.util.*;

public class Main2 {
    public static void main(String[] args) {
Linkedlist linkedlist=new Linkedlist();
linkedlist.add("arzu");
linkedlist.add("lale");
linkedlist.add("ayxan");
        LinkedList<String>list=new LinkedList<>();
        list.add("arzu");
        list.add("aygun");
        list.add("cemil");
        list.add("saleh");
        Iterator<String> iterator = list.iterator();
        while(iterator.hasNext()){
            String next= iterator.next();
            System.out.println(next);
        }
        ArrayList<String>arr=new ArrayList<>();
        Iterator<String> iterator1 = arr.iterator();
        for(String n:list){
            System.out.println(n);
        }
    }

}