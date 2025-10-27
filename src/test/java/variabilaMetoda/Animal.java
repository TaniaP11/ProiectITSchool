package variabilaMetoda;

import org.testng.annotations.Test;

public class Animal {

    public String tipAnimal;
    public boolean manifer;
    public int varsta;
    public double greutate;

    @Test

    public void metodaTest() {

        tipAnimal= "caine";
        manifer= true;
        varsta= 5;
        greutate=25.6;

        prezentareAnimal("caine", true, 5, 25.7);
        prezentareAnimal("pisica", true, 2, 10.7);
        prezentareAnimal("porumbel", false, 1, 3);




    }


    public void prezentareAnimal(String tipAnimal,boolean manifer, int varsta, double greutate) {

        System.out.println("animalul este: "+tipAnimal);
        System.out.println("animalul este manifer: "+manifer);
        System.out.println("varsta animalului este: "+varsta);
        System.out.println("greutatea animalului este: "+greutate);
    }

}
