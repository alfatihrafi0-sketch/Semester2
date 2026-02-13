import java.util.Scanner;
public class pemilihan18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
   
        double nilaiAkhir;
        int tugas, kuis, uts, uas;
        String hasil ="";
   
   System.out.println("Menghitung Nilai Akhir Mahasiswa");
   System.out.println("===============================");
    
   System.out.print("Masukan Nilai Tugas: ");
    tugas = sc.nextInt();
    
    System.out.print("Masukan Nilai Kuis: ");
    kuis = sc.nextInt();
    
    System.out.print("Masukan Nilai UTS: ");
    uts = sc.nextInt();
    
    System.out.print("Masukan Nilai UAS: ");
    uas = sc.nextInt();
    System.out.println("===============================");
    System.out.println("===============================");
   
    nilaiAkhir = (0.2 *tugas) + (0.2 * kuis) + (0.3 * uts) + (0.3 * uas);    
    
    if (tugas < 0 || tugas > 100 || 
        kuis < 0 ||  kuis > 100 || 
        uts < 0 || uts > 100 || 
        uas < 0 ||  uas > 100) {
        System.out.println("Nilai tidak valid");
    
    } else if (nilaiAkhir >= 85 ) {
        hasil = "A";
    } else if (nilaiAkhir >= 75) {
        hasil = "B+";
    } else if (nilaiAkhir >= 65) {
        hasil = "B";
    } else if (nilaiAkhir >= 60) {
        hasil = "C+";
    } else if (nilaiAkhir >= 50) {
        hasil = "C";
    } else if (nilaiAkhir >= 40) {
        hasil = "D";
    } else {
        hasil = "E";

    }
    if (hasil.equals("D") || hasil.equals("E")) {
        System.out.println("NILAI TIDAK VALID");;

    } else {
        System.out.println("Nilai Akhir: " + nilaiAkhir);
        System.out.println("Nilai Huruf: " + hasil);
        System.out.println("===============================");
        System.out.println("===============================");
        System.out.println("LULUS");
    }
     sc.close();     
    }
}

