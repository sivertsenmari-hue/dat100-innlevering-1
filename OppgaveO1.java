import java.util.Scanner;


public class OppgaveO1{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        IO.println("Skriv inn bruttoinntekten: ");
        double inntekt = scanner.nextDouble();

        double skatt = 0;

        if(inntekt > 1467200){
            skatt += (inntekt - 1467200) * 0.178;
            inntekt = 1467200;
        }

        if(inntekt > 980100){
            skatt += (inntekt - 980100) * 0.168;
            inntekt = 980100;
        }

        if(inntekt > 725050){
            skatt += (inntekt - 725050) * 0.137;
            inntekt = 725050;
        }

        if(inntekt > 318300){
            skatt += (inntekt - 318300) * 0.04;
            inntekt = 318300;
        }

        if(inntekt > 226100){
            skatt += (inntekt - 226100) * 0.017;
        }



        IO.println("Du skal betale " + skatt + " kr i skatt.");

        scanner.close();

    }
}