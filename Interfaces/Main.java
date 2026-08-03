package OOPS_JAVA.Interfaces;

public class Main {
    public static void main(String[] args) {
   Car cr = new Car(new PetrolEngine(), new Cd_player());
   cr.start("CAR");
   cr.start("MUSIC");
   Car powerCar = new Car(new PowerEngine(100), new Cd_player());
   powerCar.start("CAR");
   powerCar.start("");
   powerCar.acc();
   powerCar.stop();
    }
}
