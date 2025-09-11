import java.util.Scanner;
public class Oppgave03 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Skriv inn tall: ");
        int tall=in.nextInt();
        int fakultet=1;
        if (tall>0) {
            for (int i=1; tall>=i; i++) {
                fakultet=fakultet*i;
            }
        } else {
            System.out.println("Tallet ditt mnå være positivt");
        }
        System.out.print("Fakultet av "+tall+" er "+fakultet);
    }
}