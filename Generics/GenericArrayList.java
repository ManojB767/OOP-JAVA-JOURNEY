package OOPS_JAVA.Generics;

public class GenericArrayList <T> {

    private Object [] data;
    static private final  int DEFAULT_SIZE = 10;
    private int size = 0;

    public GenericArrayList() {
        this.data = new Object[DEFAULT_SIZE];
    }

    private boolean isFull() {
        return size == data.length;
    }

    private void reSize() {
        Object []temp = data.clone();
        data = new Object[data.length + DEFAULT_SIZE] ;
        for(int i =0 ; i < size; i++){
            this.data[i] = temp[i];
        }

    }

    public void addToList ( T n){
        if (isFull()) {
            reSize();
        }
        this.data[size++] = n;
    }
    public void printList () {
        for (int i=0 ; i < size; i++) {
            System.out.println(data[i]);
        }
    }


}