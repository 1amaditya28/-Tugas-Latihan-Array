import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = new int[5];

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan bilangan bulat ke-" + (i + 1) + ": ");
            angka[i] = input.nextInt();
        }

        int max = angka[0];
        int idxMax = 0;
        int min = angka[0];
        int idxMin = 0;

        for (int i = 1; i < angka.length; i++) {
            if (angka[i] > max) {
                max = angka[i];
                idxMax = i;
            }
            if (angka[i] < min) {
                min = angka[i];
                idxMin = i;
            }
        }

        System.out.println("\nNilai terbesar : " + max + " (di indeks " + idxMax + ")");
        System.out.println("Nilai terkecil : " + min + " (di indeks " + idxMin + ")");

        input.close();
    }
}