import java.util.Scanner;

public class Soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = new int[5];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan bilangan bulat ke-" + (i + 1) + ": ");
            angka[i] = input.nextInt();
        }

        System.out.print("\nMasukkan angka yang ingin dicari: ");
        int target = input.nextInt();

        boolean ditemukan = false;
        for (int i = 0; i < angka.length; i++) {
            if (angka[i] == target) {
                System.out.println("Angka " + target + " ditemukan di indeks ke-" + i);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Angka " + target + " tidak ditemukan dalam array.");
        }

        input.close();
    }
}