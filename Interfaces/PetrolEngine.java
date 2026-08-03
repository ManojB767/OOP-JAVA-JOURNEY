package OOPS_JAVA.Interfaces;

public class PetrolEngine implements Engine{

    @Override
    public void start() {
        System.out.println("petrol engine start with a HP of");
    }

    @Override
    public void stop() {
        System.out.println("Petrol engine stops ");
    }

    @Override
    public void acc() {
        System.out.println("petrol accelerate");
    }
}
