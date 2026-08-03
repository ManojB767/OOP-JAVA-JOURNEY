package OOPS_JAVA.Interfaces;

public  class Car {
    private Engine en;
    private Media md;
    public Car(Engine p, Cd_player cd){
        this.en = p;
        this.md = cd;
    }
   public void start(String st){
        if(st.equals("CAR")) {
            en.start();
        }else{
            md.start();
        }
   }
   void acc(){
        en.acc();
   }
   void stop(){
        en.stop();
   }


}