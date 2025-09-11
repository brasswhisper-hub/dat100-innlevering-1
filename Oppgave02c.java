import java.util.Scanner;
public class Oppgave02c {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean feil;
        for (int i=0; i<=9; i++) {    
            System.out.print("\n Skriv inn din oppnådde poengsum: ");
            int poengsum = in.nextInt();
            if (poengsum >= 0 && poengsum <= 40) {
            System.out.print("Din karakter tilsvarer en F");
            } else if (poengsum >=41 && poengsum <=49) {
            System.out.print("Din karakter tilsvarer en E");
            } else if (poengsum >=50 && poengsum <=61) {
            System.out.print("Din karakter tilsvarer en D");
            } else if (poengsum >=62 && poengsum <=77) {
            System.out.print("Din karakter tilsvarer en C");
            } else if (poengsum >=78 && poengsum <=89) {
            System.out.print("Din karakter tilsvarer en B");
            } else if (poengsum >=90 && poengsum <=100) {
            System.out.print("Din karakter tilsvarer en A");
            } else {
            System.out.print("Ugyldig verdi, prøv på nytt ");
                do {
                    if (poengsum >=0 && poengsum <=100) {
                        feil =false;
                    } else {
                        feil=true;
                        System.out.print("\n Prøv på nytt ");
                        int sjekk = in.nextInt();
                        if (sjekk >=0 && sjekk<=100) {
                            feil=false;
                        }
                    }
                } while(feil);
            }
        }
        in.close();
    }
}

