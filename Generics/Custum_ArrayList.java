package OOPS_JAVA.Generics;

import java.util.ArrayList;

public class Custum_ArrayList {
    private int[] data;
    static private int DEFAULT_SIZE = 10;
    private int size = 0;

    public void createArrayList() {
        this.data = new int[DEFAULT_SIZE];
    }

    private boolean isFull() {
        return size == data.length;
    }

    private void reSize() {
        int [] temp = data.clone();
        data = new int[data.length + DEFAULT_SIZE] ;
        for(int i =0 ; i < size; i++){
            this.data[i]=temp[i];
        }

    }

        public void addToList ( int n){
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