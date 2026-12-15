public class latihan {
    public static void main(String[] args) {
        int[] data = { 80, 85, 93, 88, 77,};
        
        // 1. Input 5 bilangan; tampilkan jumlah dan rata-rata.
        System.out.println("==== Jumlah dan Rata-rata ====");
        int jumlah = 0;
        for (int i = 0; i < data.length; i++) {
            jumlah += data[i];
        }
        double rata = (double) jumlah / data.length;
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println("\nJumlah: " + jumlah);
        System.out.println("Rata-rata: " + rata);

        //2. Cetak elemen genap beserta indeksnya.
        System.out.println("==== Elemen Genap dan Indeksnya ====");
        Boolean adagenap = false;
        for (int i = 0; i < data.length; i++) {
            if (data[i] % 2 == 0) {
                System.out.println("Elemen genap: " + data[i] + " pada indeks: " + i);
                adagenap = true;
            }
        }
        if (!adagenap) {
            System.out.println("Tidak ada elemen genap.");
        }

        //3. Cari nilai terbesar dan terkecil beserta indeksnya.
        System.out.println("==== Nilai Terbesar dan Terkecil ====");
        int terbesar = data[0];
        int terkecil = data[0];
        int indeksTerbesar = 0;
        int indeksTerkecil = 0;

        for (int i = 1; i < data.length; i++) {
            if (data[i] > terbesar) {
                terbesar = data[i];
                indeksTerbesar = i;
            }
            if (data[i] < terkecil) {
                terkecil = data[i];
                indeksTerkecil = i;
            }
        }

        System.out.println("Nilai terbesar: " + terbesar + " pada indeks: " + indeksTerbesar);
        System.out.println("Nilai terkecil: " + terkecil + " pada indeks: " + indeksTerkecil);


        // 4. Cari sebuah angka dalam array (pencarian linear).
        System.out.println("==== Pencarian Linear ====");
        int target = 88; // Angka yang dicari pada pencarian linear
        int indeks = -1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                indeks = i;
                break;
            }
        }
        if (indeks != -1) {
            System.out.println("Angka " + target + " ditemukan pada indeks: " + indeks);
        } else {
            System.out.println("Angka " + target + " tidak ditemukan.");
        }
    }
}