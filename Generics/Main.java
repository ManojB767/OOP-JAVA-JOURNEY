package OOPS_JAVA.Generics;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        Custum_ArrayList l = new Custum_ArrayList();
//        l.createArrayList();
//        for(int i=0; i < 23; i++) {
//            l.addToList(i+1);
//        }
//        l.printList();
        GenericArrayList<String> lt = new GenericArrayList<>();
        for(int i=0; i < 23; i++) {
            lt.addToList(""+i+1);
        }


    }
}
