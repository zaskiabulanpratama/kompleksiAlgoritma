import java.util.Scanner;

public class KuadratIterasi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan bilangan bulat n: ");
        int n = scanner.nextInt();
        
        // Inisialisasi hasil dengan 1 (seperti pangkat 0)
        long hasil = 1;  // Gunakan long untuk menghindari overflow pada n besar
        
        // Iterasi sebanyak 2 kali untuk pangkat 2
        for (int i = 0; i < 2; i++) {
            hasil *= n;
            System.out.println("Iterasi ke-" + (i + 1) + ": hasil sementara = " + hasil);
        }
        
        System.out.println("Hasil pangkat dua dari " + n + " adalah: " + hasil);
        
        scanner.close();
    }
}



    
