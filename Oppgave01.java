import java.util.Scanner;
public class Oppgave01 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Skriv inn bruttoinntekt: ");
        double brutto = in.nextDouble();
        if (brutto >=217401 && brutto <=306050) {
            double skatt1=brutto*0.017;
            System.out.println("Du skal betale "+skatt1+" i skatt");
        } else if (brutto >=306051 && brutto <=697150) {
            double skatt2=(brutto*0.04)+(brutto*0.017);
            System.out.println("Du skal betale "+skatt2+" i skatt");
        } else if (brutto>=697151 && brutto<=942400) {
            double skatt3=(brutto*0.137)+(brutto*0.017)+(brutto*0.04);
            System.out.println("Du skal betale "+skatt3+" i skatt");
        } else if (brutto>=942401 && brutto<=1410750) {
            double skatt4=(brutto*0.167)+(brutto*0.017)+(brutto*0.04)+(brutto*0.137);
            System.out.println("Du skal betale "+skatt4+" i skatt");
        } else if (brutto>=1410751) {
            double skatt5=(brutto*0.177)+(brutto*0.017)+(brutto*0.04)+(brutto*0.137)+(brutto*0.167);
            System.out.println("Du skal betale "+skatt5+" i skatt");
        } else {
            System.out.println("Du skal ikke betale trinnskatt");
        }
    }
}