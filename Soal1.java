import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] angka = new double[5];
        double jumlah = 0;

        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
            angka[i] = input.nextDouble();
            jumlah += angka[i];
        }

        double rataRata = jumlah / angka.length;

        System.out.println("\nJumlah    : " + jumlah);
        System.out.println("Rata-rata : " + rataRata);

        input.close();
    }
}