import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<VägFordon> fordon = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println(" TRAFIKVERKETS FORDONSREGISTER");
            System.out.println("1. Skapa Bil");
            System.out.println("2. Skapa Lastbil");
            System.out.println("3. Lista alla fordon");
            System.out.println("0. Avsluta");
            System.out.print("Välj ett alternativ: ");

            int val = input.nextInt();
            input.nextLine();

            switch (val) {
                
                case 1 -> {
                    try {
                        System.out.print("Registreringsnummer (ABC123): ");
                        String reg = input.nextLine();

                        System.out.print("Ägare: ");
                        String ägare = input.nextLine();

                        System.out.print("Färg: ");
                        String färg = input.nextLine();

                        System.out.print("Vikt (kg): ");
                        double vikt = input.nextDouble();

                        System.out.print("Antal sittplatser: ");
                        int sittplatser = input.nextInt();

                        Bil bil = new Bil(reg, ägare, färg, vikt, sittplatser);
                        fordon.add(bil);

                        System.out.println("Bil skapad!");
                    } catch (Exception e) {
                        System.out.println("Fel: " + e.getMessage());
                    }
                }

             
                case 2 -> {
                    try {
                        System.out.print("Registreringsnummer (ABC123): ");
                        String reg = input.nextLine();

                        System.out.print("Ägare: ");
                        String ägare = input.nextLine();

                        System.out.print("Färg: ");
                        String färg = input.nextLine();

                        System.out.print("Vikt (kg): ");
                        double vikt = input.nextDouble();

                        System.out.print("Lastkapacitet (ton): ");
                        double last = input.nextDouble();

                        Lastbil lastbil = new Lastbil(reg, ägare, färg, vikt, last);
                        fordon.add(lastbil);

                        System.out.println("Lastbil skapad!");
                    } catch (Exception e) {
                        System.out.println("Fel: " + e.getMessage());
                    }
                }

                case 3 -> {
                   if (fordon.isEmpty()) {
                        System.out.println("Inga fordon registrerade ännu.");
                    } else {
                        System.out.println("\n--- Registrerade fordon ---");
                        for (VägFordon f : fordon) {
                            System.out.println(f);
                        }
                    }
                }

                case 0 -> {
                    System.out.println("Avslutar programmet...");
                    return; 
                }

                default -> System.out.println("Ogiltigt val, försök igen!");
            }
        }
    }
}
