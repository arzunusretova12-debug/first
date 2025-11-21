public class Myarray<T> {
private  int size; //element sayi
private final int DEFAULT_CAPASITY=10;
private Object[] myarray;
public Myarray(){
    myarray=new Object[DEFAULT_CAPASITY];
}
public Myarray(int capasity){
    myarray=new Object[capasity];
}
private void ensurecapasity() {
    if (size == myarray.length) {
        int newcapasity = (myarray.length) * 2;
    Object[] newmyarray = new Object[newcapasity];
  for(int i=0;i<myarray.length;i++){
      newmyarray[i]=myarray[i];
  }    myarray=newmyarray;}
}
public void add(T element){
    ensurecapasity();
    myarray[size++]=element;
}
public int size(){
    return size;
}
public T get(int index){
    if(index<0||index>=size){
        throw new IndexOutOfBoundsException("exceptionnn");
    }
    return (T)myarray[index];
}
public void remove(int index){
    for(int i=index;i<size-1;i++){
        myarray[i]=myarray[i+1];
    }
    myarray[--size]=null;
}
}
