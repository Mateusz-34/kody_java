import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedList<Osoba> listaOsob = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);

        boolean koniec = false;

        while (!koniec) {
            System.out.println("\nMENU:");
            System.out.println("1. Wyswietlenie osob");
            System.out.println("2. Dopisanie osoby");
            System.out.println("3. Wyszukiwanie osoby po peselu");
            System.out.println("4. Koniec");
            System.out.print("Wybierz opcje: ");

            int opcja = scanner.nextInt();
            scanner.nextLine();

            switch (opcja) {
                case 1:
                    if (listaOsob.isEmpty()) {
                        System.out.println("Lista osob jest pusta.");
                    } else {
                        for (int i = 0; i < listaOsob.size(); i++) {
                            System.out.println(listaOsob.get(i));
                        }
                    }
                    break;
                case 2:
                    System.out.println("Wprowadz dane osoby:");

                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("IMIE: ");
                    String imie = scanner.nextLine();

                    System.out.print("NAZWISKO: ");
                    String nazwisko = scanner.nextLine();

                    System.out.print("PESEL: ");
                    String pesel = scanner.nextLine();

                    Osoba osoba = new Osoba(id, imie, nazwisko, pesel);
                    listaOsob.add(osoba);

                    System.out.println("Dodano osobe!");
                    break;
                case 3:
                    System.out.print("Podaj pesel: ");
                    String szukanyPesel = scanner.nextLine();

                    boolean znaleziono = false;

                    for (int i = 0; i < listaOsob.size(); i++) {
                        if (szukanyPesel.equals(listaOsob.get(i).getPesel())) {
                            System.out.println(listaOsob.get(i));
                            znaleziono = true;
                        }
                    }

                    if (!znaleziono) {
                        System.out.println("Nie znaleziono osoby o podanym PESEL-u.");
                    }
                    break;
                case 4:
                    koniec = true;
                    System.out.println("Koniec programu.");
                    break;

                default:
                    System.out.println("Nieprawidlowa opcja! Wybierz od 1 do 4.");
                    break;
            }
        }
        scanner.close();
    }
}
