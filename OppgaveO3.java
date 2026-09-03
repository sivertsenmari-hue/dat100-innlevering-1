import java.util.Scanner;

public class OppgaveO3{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        IO.println("Skriv inn et heltall: ");
        int n = scanner.nextInt();

        int x = 1;
        int i = 1;

        while(i <= n){
            x = x * i;
            i++;
        }

        IO.println(n + "! er " + x);

        scanner.close();

    }
}