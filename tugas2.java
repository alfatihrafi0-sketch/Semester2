import java.util.Scanner;

public class tugas2 {

        Scanner sc = new Scanner(System.in);    

    public static void inputData(String[][] jadwal, Scanner sc) {

        for (int i = 0; i < jadwal.length; i++) {

            System.out.println("\nData Jadwal ke-" + (i + 1));

            System.out.print("Nama Mata Kuliah : ");
            jadwal[i][0] = sc.nextLine();

            System.out.print("Ruang            : ");
            jadwal[i][1] = sc.nextLine();

            System.out.print("Hari             : ");
            jadwal[i][2] = sc.nextLine();

            System.out.print("Jam              : ");
            jadwal[i][3] = sc.nextLine();
        }
    }

    public static void tampilSemua(String[][] jadwal) {

        System.out.println("\n===============================");
        System.out.println("        JADWAL KULIAH          ");
        System.out.println("===============================");

        System.out.printf("%-25s %-20s %-15s %-15s\n",
                "Nama MK", "Ruang", "Hari", "Jam");

        for (int i = 0; i < jadwal.length; i++) {
            System.out.printf("%-25s %-20s %-15s %-15s\n",
                    jadwal[i][0],
                    jadwal[i][1],
                    jadwal[i][2],
                    jadwal[i][3]);
        }
    }

    public static void cariHari(String[][] jadwal, String hariCari) {

        System.out.println("\nJadwal pada hari " + hariCari + ":");

        boolean ditemukan = false;

        for (int i = 0; i < jadwal.length; i++) {

            if (jadwal[i][2].equalsIgnoreCase(hariCari)) {

                System.out.println(jadwal[i][0] + " | " +
                                   jadwal[i][1] + " | " +
                                   jadwal[i][3]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada jadwal pada hari tersebut.");
        }
    }

    public static void cariMatkul(String[][] jadwal, String mkCari) {

        System.out.println("\nHasil pencarian mata kuliah: " + mkCari);

        boolean ditemukan = false;

        for (int i = 0; i < jadwal.length; i++) {

            if (jadwal[i][0].equalsIgnoreCase(mkCari)) {

                System.out.println("Ruang : " + jadwal[i][1]);
                System.out.println("Hari  : " + jadwal[i][2]);
                System.out.println("Jam   : " + jadwal[i][3]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Mata kuliah tidak ditemukan.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah jadwal kuliah: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[][] jadwal = new String[n][4];

        inputData(jadwal, sc);

        tampilSemua(jadwal);

        System.out.print("\nMasukkan hari yang ingin dicari: ");
        String hari = sc.nextLine();
        cariHari(jadwal, hari);

        System.out.print("\nMasukkan nama mata kuliah yang ingin dicari: ");
        String mk = sc.nextLine();
        cariMatkul(jadwal, mk);

        sc.close();
    }
}

    
