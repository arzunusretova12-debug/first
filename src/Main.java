import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
    Myarray<String>arr=new Myarray<>();
    arr.add("arzu");
    arr.add("sema");
    arr.add("lale");
        System.out.println(arr.size());
        System.out.println(arr.get(2));
   arr.remove(9);
        for(int i=0;i<(arr.size());i++){
            System.out.println(arr.get(i));
        }
        System.out.println(arr.get(2));

        }}