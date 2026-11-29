package jobsheet12;

import java.util.Scanner;

public class rekapLaundryModifikasi17 {
    static void inputData(int[][] data, String[] layanan, int jmlHari, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan: " + layanan[i]);
            for (int j = 0; j < jmlHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        System.out.println("\n======================================================================");
        System.out.printf("%-15s | %-10s |", "Layanan", "Harga/kg");
        for (int j = 0; j < jmlHari; j++) {
            System.out.printf(" %-9s |", "Hari ke-" + (j + 1));
        }
        System.out.println("\n======================================================================");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s | Rp%-8d |", layanan[i], harga[i]);
            for (int j = 0; j < jmlHari; j++) {
                System.out.printf(" %-9d |", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("======================================================================");
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n--- Rincian Pendapatan per Layanan ---");
        int totalSemua = 0;
        for (int i = 0; i < layanan.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * harga[i];
            totalSemua += pendapatan;
            System.out.printf("%-15s: %d kg x Rp%,d = Rp%,d\n", layanan[i], berat, harga[i], pendapatan);
        }
        System.out.printf("Total Pendapatan Keseluruhan: Rp%,d\n", totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] dataCucian = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            sc.nextLine();
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Masukkan harga/kg untuk " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
        }

        inputData(dataCucian, layanan, jmlHari, sc);
        tampilTabel(dataCucian, layanan, harga, jmlHari);
        layananTertinggi(dataCucian, layanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1));

        hitungPendapatan(dataCucian, layanan, harga);
        sc.close();
    }
}
