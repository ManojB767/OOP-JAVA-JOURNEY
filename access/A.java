package OOPS_JAVA.access;

public class A {
    int num;
    String name;
    private int[]arr;
    protected int x=10;

    public A(int num, String name) {
        this.num = num;
        this.name = name;
        this.arr = new int[num];
        for(int i =0 ; i < num;i++){
            arr[i]= i;
        }
    }
    public void setArr(int[] arr){
        this.arr=arr;
    }
    int []  getArr(){
        System.out.println("im in object "+ name);
        System.out.println(x);
        return arr;
    }


}
