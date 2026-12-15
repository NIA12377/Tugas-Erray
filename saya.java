import java.util.Scanner;
public class saya {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String data;
            //1
        int[]angka = {80, 65, 90, 72, 88};
        for (int i = 0; i < angka.length; i++) {
            System.out.println(angka[i]);
        }

        int nilai1= angka [0];
        System.out.println(nilai1);
        int jumlah = 0;
        for (int i = 0; i < angka.length; i++) {
            jumlah += angka[i];
        }
        System.out.println("===============================");
        double rata = (double) jumlah / angka.length;
        System.out.println("Jumlah total: " + jumlah);
        System.out.println("Rata-rata: " + rata);
        System.out.println();
        System.out.println("================================");



        //2
        int[] nilai = {32, 10, 90, 100, 80};
        System.out.println("Banyak elemen: " + nilai.length);
        System.out.println("Elemen pertama: " + nilai[0]);
        System.out.println("Elemen terakhir: " + nilai[nilai.length - 1]);
        nilai[1] = 70;
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("nilai[" + i + "] = " + nilai[i]);
        }
        System.out.println("===============================");
        //3
        int maks = nilai[0], min = nilai[0];
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < nilai.length; i++) {
        if (nilai[i] > maks) {
        maks = nilai[i]; iMaks = i;
        }
        if (nilai[i] < min) {
        min = nilai[i]; iMin = i;
        }
        System.out.println("Nilai maksimum: " + maks + " (indeks: " + iMaks + ")");
        System.out.println("Nilai minimum: " + min + " (indeks: " + iMin + ")");
        System.out.println("===============================");
        }

        //4
        int[] base = {7, 3, 9, 3, 5};
        int target = 3;
        int indeks = -1, banyak = 0;
        for (int o = 0; o < base.length; o++) {
        if (base[o] == target) {
        if (indeks == -1) { indeks = o; }banyak++;
        }
        }
        if (indeks == -1) { System.out.println("tidak ditemukan"); }
        else { System.out.println("di indeks " + indeks); }
    }

}



