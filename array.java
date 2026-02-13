import java.util.Scanner;

public class array {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.println("=============================");
    System.out.println("===Menghitung IP Mahasiswa===");
    System.out.println("=============================");
    System.out.print("Masukan Jumlah Mata Kuliah :");
    int jumlahMK = sc.nextInt();
    sc.nextLine();
    
    String[] namaMK = new String[jumlahMK];
    int[] sks = new int[jumlahMK];
    double[] nilaiAngka = new double[jumlahMK];
    double bobotNilai[] = new double[jumlahMK];
    String [] huruf = new String[jumlahMK];
    
    double totalBobot = 0;
    int totalSKS = 0;

    for (int i = 0; i < jumlahMK; i++) {
        System.out.print("Masukan nama mata kuliah ke-" + (i + 1) + ":");
        namaMK[i] = sc.nextLine();
       
        System.out.print("Masukan jumlah sks:");
        sks[i] = sc.nextInt();
        sc.nextLine();

        System.out.print("Nilai Angka:");
        nilaiAngka[i] = sc.nextDouble();
        sc.nextLine();
        System.out.println("-----------------------------");

     if (nilaiAngka[i] > 80 && nilaiAngka[i] <= 100) {
                huruf[i] = "A";
                bobotNilai[i] = 4.0;
            } else if (nilaiAngka[i] > 73) {
                huruf[i] = "B+";
                bobotNilai[i] = 3.5;
            } else if (nilaiAngka[i] > 65) {
                huruf[i] = "B";
                bobotNilai[i] = 3.0;
            } else if (nilaiAngka[i] > 60) {
                huruf[i] = "C+";
                bobotNilai[i] = 2.5;
            } else if (nilaiAngka[i] > 50) {
                huruf[i] = "C";
                bobotNilai[i] = 2.0;
            } else if (nilaiAngka[i] > 39) {
                huruf[i] = "D";
                bobotNilai[i] = 1.0;
            } else {
                huruf[i] = "E";
                bobotNilai[i] = 0.0;
            }
            
            totalBobot += bobotNilai[i] * sks[i];
            totalSKS += sks[i];
        }

        double ip = totalBobot / totalSKS;

             System.out.println("===============================================");
        System.out.println("Hasil Konversi Nilai");
        System.out.println("===============================================");
        System.out.printf("%-30s %-12s %-12s %-12s\n",
                "Nama MK", "Nilai Angka", "Nilai Huruf", "Bobot");

        for (int i = 0; i < jumlahMK; i++) {
            System.out.printf("%-30s %-12.2f %-12s %-12.2f\n",
                    namaMK[i],
                    nilaiAngka[i],
                    huruf[i],
                    bobotNilai[i]);
        }

        System.out.println("===============================================");
        System.out.printf("IP Semester : %.2f\n", ip);

        sc.close();
    }
}

                                                                                            