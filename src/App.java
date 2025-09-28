import java.util.Scanner;
import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] personnummer = new int[20];
        String[] namn = new String[20];
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n--- Bussbokning ---");
            System.out.println("1. Lägga till en passagerare – boka en obokad plats");
            System.out.println("2. Skriv ut hur många lediga platser det finns");
            System.out.println("3. Beräkna vinsten av antalet sålda biljetter (299.90 kr/st)/ Barn:(149.90 kr/st).");
            System.out.println("4. Hitta bokning");
            System.out.println("5. Ta bort bokning");
            System.out.println("6. Avsluta");

            boolean validChoice = false;
            while (!validChoice) {
                System.out.print("Val: ");
                String input = sc.nextLine().trim();
                try {
                    choice = Integer.parseInt(input);
                    if (choice < 1 || choice > 6) {
                        System.out.println("Välj ett alternativ mellan 1 och 6.");
                    } else {
                        validChoice = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skriv en siffra mellan 1 och 6.");
                }
            }

            if (choice == 1) {
                utils.laggTillPassagerare(personnummer, namn, sc);
            } else if (choice == 2) {
                utils.visaLedigaPlatser(personnummer);
            } else if (choice == 3) {
                utils.visaIntakter(personnummer);
            } else if (choice == 4) {
                utils.hittaBokning(personnummer, namn, sc);
            } else if (choice == 5) {
                utils.taBortBokning(personnummer, namn, sc);
            }
            sc.nextLine();

        }
        sc.close();
    }

}
