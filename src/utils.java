import java.time.LocalDate;
import java.util.Scanner;

public class utils {

     public static void laggTillPassagerare(int[] personnummer, String[] namn, Scanner sc) {
        System.out.print("Ange namn: ");
        String inputNamn = sc.nextLine();
        System.out.print("Ange födelsedatum (YYYYMMDD): ");
        int inputFd = sc.nextInt(); 

        for (int i = 0; i < personnummer.length; i++) {
            if (personnummer[i] == 0) {
                personnummer[i] = inputFd;
                namn[i] = inputNamn;
                System.out.println("Passagerare bokad på plats " + (i + 1));
                return;
            }
        }
        System.out.println("Inga lediga platser!");
    }

    public static void visaLedigaPlatser(int[] personnummer) {
        int lediga = 0;
        for (int p : personnummer) {
            if (p == 0)
                lediga++;
        }
        System.out.println("Det finns " + lediga + " lediga platser");
    }

    public static void visaIntakter(int[] personnummer) {
        String idag = LocalDate.now().toString().replace("-", "");
        int idagInt = Integer.parseInt(idag);
        int gräns18 = idagInt - 180000;

        double total = 0;
        for (int p : personnummer) {
            if (p != 0) {
                if (p > gräns18) {
                    total += 149.90;
                } else {
                    total += 299.90;
                }
            }
        }
        System.out.println("Totala intäkter: " + total + " kr");
    }

     public static void hittaBokning(int[] personnummer, String[] namn, Scanner sc) {
        System.out.print("Ange namn eller personnummer (YYYYMMDD): ");
        String input = sc.nextLine(); 

        for (int i = 0; i < personnummer.length; i++) {
            if (personnummer[i] != 0) {
                if (namn[i].equalsIgnoreCase(input) || String.valueOf(personnummer[i]).equals(input)) {
                    System.out.println("Bokning hittad: " + namn[i] + " Födelsedatum: " + personnummer[i] + " plats: " + (i + 1));
                    return;
                }
            }
        }
        System.out.println("Ingen bokning hittad.");
    }
    public static void taBortBokning(int[] personnummer, String[] namn, Scanner sc) {
        System.out.print("Ange namn eller personnummer att ta bort: ");
        String input = sc.nextLine();

        for (int i = 0; i < personnummer.length; i++) {
            if (personnummer[i] != 0) {
                if (namn[i].equalsIgnoreCase(input) || String.valueOf(personnummer[i]).equals(input)) {
                    System.out.println("Bokning borttagen: " + namn[i] + " fd: " + personnummer[i] + " plats: " + (i + 1));
                    personnummer[i] = 0;
                    namn[i] = null;
                    return;
                }
            }
        }
        System.out.println("Ingen bokning hittad att ta bort.");
    }

}
