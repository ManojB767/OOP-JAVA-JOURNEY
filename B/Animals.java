package OOPS_JAVA.B;

public class Animals {
    String species ;
    static int population;
    String country;
    double weight;
    boolean male;

    public Animals(String species, String country, double weight, boolean male) {
        this.species = species;
        this.country = country;
        this.weight = weight;
        this.male = male;
    }

    Animals(){
        this.species = "";
        this.country = "";
        this.weight = -1;
        this.male = false;
    }

}
class Cats extends Animals{
    String type;
    String location;
    boolean pack;

    Cats(String type,String location, boolean pack){
        this.type=type;
        this.location =location;
        this.pack=pack;

    }

    public Cats(String species, String country, double weight, boolean male, String type, String location, boolean pack) {
        super(species, country, weight, male);
        this.type = type;
        this.location = location;
        this.pack = pack;
    }
    public void toPrint(){
        System.out.println(this.species);
        System.out.println(this.country);
        System.out.println(this.weight);
        System.out.println(this.male);
        System.out.println(this.type);
        System.out.println(this.location);
        System.out.println(this.pack);
    }

}
