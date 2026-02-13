import java.util.Scanner;

public class perulangan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    System.out.print("Masukan Nim Anda:");  
    String nim = sc.nextLine();
    int n = Integer.parseInt(nim.substring(nim.length() - 2));
    System.out.println("n:" + n);

     if (n < 10) {
        n += 10; 
     }
     System.out.println("output:");
     for (int i = 1; i <= n; i++) {
         if (i == 10 || i == 15) {
            continue;
         }
         if (i % 3 == 0) {
            System.out.print("# ");
         } else if (i % 2 == 0) {
            System.out.print(i +" ");
         } else {
            System.out.print("* ");
         }
     }
      
     sc.close();        
  }
}
