import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = new int[5];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan bilangan bulat ke-" + (i + 1) + ": ");
            angka[i] = input.nextInt();
        }

        System.out.println("\nElemen genap beserta indeksnya:");
        boolean adaGenap = false;

        for (int i = 0; i < angka.length; i++) {
            if (angka[i] % 2 == 0) {
                System.out.println("Indeks " + i + " -> nilai: " + angka[i]);
                adaGenap = true;
            }
        }

        if (!adaGenap) {
            System.out.println("Tidak ada elemen genap.");
        }

        input.close();
    }
}