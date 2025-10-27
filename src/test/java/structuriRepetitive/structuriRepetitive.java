package structuriRepetitive;

import org.testng.annotations.Test;

public class structuriRepetitive {

    //structuri repetitive: for, while, for-each, do-while

    @Test
    public void metodaTest() {

        //afisareNumere(100);
        afisareNumerePare(50);

    }

//afisam primele n numere

    public void afisareNumere(int capat) {

        for (int index = 0; index < capat; index++) {

            System.out.println("Vrea sa afisez numarul " + index);
        }


    }

    public void afisareNumerePare(int capat) {
        for (int index = 0; index <= capat; index++) {
            if (index % 2 == 0) {
                System.out.println("Vreau sa afisez: " + index);
            }
        }
    }
}