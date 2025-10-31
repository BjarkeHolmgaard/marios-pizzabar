import java.util.Scanner;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    private static Menu menu = new Menu();
    private static ArrayList<Bestilling> aktiveOrdrer = new ArrayList<>();
    private static Bestillingsarkiv arkiv = new Bestillingsarkiv("arkiv.txt");

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        boolean kør = true;

        while (kør) {
            System.out.println("\n--- MARIOS PIZZABAR ---");
            menu.visMenu();
            System.out.println("\nVælg en funktion:");
            System.out.println("1. Opret ordre");
            System.out.println("2. Se aktive ordrer");
            System.out.println("3. Se arkiv");
            System.out.print("Valg: ");
            int valg = sc.nextInt();
            sc.nextLine();

            switch (valg) {
                case 1 -> opretOrdre(sc);
                case 2 -> seAktiveOrdrer(sc);
                case 3 -> arkiv.visArkiv();
                default -> System.out.println("Ugyldigt valg.");
            }
        }
        sc.close();
    }

    private static void opretOrdre(Scanner sc) {
        System.out.print("Indtast kundens navn: ");
        String navn = sc.nextLine();
        Kunde kunde = new Kunde(navn);

        System.out.print("Indtast afhentningstid (fx 18:30): ");
        String tid = sc.nextLine();

        ArrayList<Pizza> valgtePizzaer = new ArrayList<>();
        boolean tilføj = true;
        while (tilføj) {
            System.out.print("Indtast pizza nr. (1-30): ");
            int nr = sc.nextInt();
            sc.nextLine();
            valgtePizzaer.add(menu.getPizza(nr - 1));

            System.out.print("Tilføj en pizza mere? (ja/nej): ");
            String svar = sc.nextLine();
            if (!svar.equalsIgnoreCase("ja")) tilføj = false;
        }

        Bestilling b = new Bestilling(kunde, valgtePizzaer, tid);
        aktiveOrdrer.add(b);
        System.out.println("Ordre oprettet: " + b);
    }

    private static void seAktiveOrdrer(Scanner sc) throws IOException {
        if (aktiveOrdrer.isEmpty()) {
            System.out.println("Ingen aktive ordrer.");
            return;
        }
        System.out.println("\nAktive ordrer:");
        for (int i = 0; i < aktiveOrdrer.size(); i++) {
            System.out.println((i + 1) + ". " + aktiveOrdrer.get(i));
        }
        System.out.print("Indtast nr. på ordre der er afhentet (0 for ingen): ");
        int nr = sc.nextInt();
        sc.nextLine();
        if (nr > 0 && nr <= aktiveOrdrer.size()) {
            Bestilling afsluttet = aktiveOrdrer.remove(nr - 1);
            arkiv.gemBestilling(afsluttet);
            System.out.println("Ordre gemt i arkiv: " + afsluttet);
        }
    }
}