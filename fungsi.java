public class fungsi {
    
   public static int hitungPendapatanCabang(int[][] dataStok, int[] daftarHarga, int cabangKe) {

        int jumlah = 0;

        for (int j = 0; j < dataStok[cabangKe].length; j++) {
            jumlah += dataStok[cabangKe][j] * daftarHarga[j];
        }

        return jumlah;
    }

    public static String tentukanStatusCabang(int totalPendapatan) {

        if (totalPendapatan > 1500000) {
            return "Sangat Baik";
        } else {
            return "Perlu Evaluasi";
        }
    }

    public static void main(String[] args) {

        int[][] dataStok = {
            {10, 5, 15, 7},
            {6, 11, 9, 12},
            {2, 10, 10, 5},
            {5, 7, 12, 9}
        };

        int[] daftarHarga = {75000, 50000, 60000, 10000};

        int totalSemuaCabang = 0;

        System.out.println("=== Laporan Pendapatan RoyalGarden ===");
        System.out.println("========================================");

        for (int i = 0; i < dataStok.length; i++) {

            int totalCabang = hitungPendapatanCabang(dataStok, daftarHarga, i);
            String statusCabang = tentukanStatusCabang(totalCabang);

            totalSemuaCabang += totalCabang;

            System.out.println("Cabang RoyalGarden " + (i + 1));
            System.out.println("Total Pendapatan : Rp " + totalCabang);
            System.out.println("Status           : " + statusCabang);
            System.out.println("----------------------------------------");
        }

        System.out.println("Total Seluruh Cabang : Rp " + totalSemuaCabang);
    }
}