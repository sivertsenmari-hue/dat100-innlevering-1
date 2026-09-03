import java.util.Scanner;

public class OppgaveO2{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int studenter;


        for(studenter = 0; studenter <= 9; studenter++) {

            IO.println("Skriv inn poengsummen: ");
            int poengsum = scanner.nextInt();

            while (poengsum > 100 || poengsum < 0){
                IO.println("Skriv inn gyldig poengsum: ");
                poengsum = scanner.nextInt();
            }

            if(poengsum >= 90 && poengsum <= 100){
                IO.println("Karakter A");
            } else if(poengsum >= 80 && poengsum <= 89){
                IO.println("Karakter B");
            } else if(poengsum >= 60 && poengsum <= 79){
                IO.println("Karakter C");
            } else if(poengsum >= 50 && poengsum <= 59){
                IO.println("Karakter D");
            } else if(poengsum >= 40 && poengsum <= 49){
                IO.println("Karakter E");
            } else if(poengsum >= 0 && poengsum <= 39){
                IO.println("Karakter F");
            }

        }



        scanner.close();
    }
}