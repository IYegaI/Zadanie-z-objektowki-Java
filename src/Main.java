
import java.util.Random;
import java.util.Scanner;

public class Main {

    static final int N = 50;

    public static void wypelnijTablice(int[] tablica) {
        Random random = new Random();

        for (int i = 0; i < N; i++) {
            tablica[i] = random.nextInt(100) + 1;
        }
    }

    public static int szukaj(int[] tablica, int szukana) {
        tablica[N] = szukana;

        int i = 0;

        while (tablica[i] != szukana) {
            i++;
        }

        if (i == N) {
            return -1;
        }

        return i;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] tablica = new int[N + 1];

        wypelnijTablice(tablica);

        System.out.println("Zawartosc tablicy:");

        for (int i = 0; i < N; i++) {
            System.out.print(tablica[i]);

            if (i < N - 1) {
                System.out.print(", ");
            }
        }

        System.out.print("\nPodaj szukana liczbe: ");
        int szukana = scanner.nextInt();

        int wynik = szukaj(tablica, szukana);

        if (wynik == -1) {
            System.out.println("Nie znaleziono liczby w tablicy.");
        } else {
            System.out.println("Znaleziono liczbe pod indeksem: " + wynik);
        }

        scanner.close();
    }
}
