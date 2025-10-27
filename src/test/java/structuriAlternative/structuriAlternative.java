package structuriAlternative;

import org.testng.annotations.Test;

import java.sql.SQLOutput;

public class structuriAlternative {

    //In programare exista 2 tiouri de structuri: alternative si repetitive
    //Structuri alterntive: if... then... else/switch...case

    @Test

    public void metodaTest() {

        //verificaPersoanaMajora(16);
        //verificaPersoanaMajora(21);
        //verificareNumarPar(25);
        //verificareNumarPar(20);

         zileleSaptamanii(8);

    }

    public void verificaPersoanaMajora(int varsta){

       if (varsta>=18){
           System.out.println("persoana cu varsta de "+varsta+" este majora.");
       }
       else{
           System.out.println("persoana cu varsta de "+varsta+" este minora.");
       }
    }

    public void verificareNumarPar(int numar) {

        if(numar%2==0) {
            System.out.println(numar + " Este numar par");

        }
        else{
            System.out.println(numar + " Este numar impar");
        }
    }
public void zileleSaptamanii (int zi) {
        switch (zi) {

            case 1:
                System.out.println("Astazi este luni.");
                break;
            case 2:
                System.out.println("Astazi este marti");
                break;
            case 3:
                System.out.println("Astazi este miercuri");
                break;
            case 4:
                System.out.println("Astazi este joi.");
                break;
            case 5:
                System.out.println("Astazi este vineri");
                break;
            case 6:
                System.out.println("Astazi este sambata");
                break;
            case 7:
                System.out.println("Astazi este duminica");
                break;
            default:
                System.out.println("Nu mai exista zile");

                //se foloseste switch case cand navighezi prin meniuri
        }
}


}



//Verificăm dacă un număr este pozitiv și divizibil cu 5.