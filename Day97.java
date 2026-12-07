import java.util.Scanner;
public class Day97 {
    public static int faktorial(int n){
        if (n <=1) {
            return 1;
        }
        return  n*faktorial(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Nilai n: ");
        int n = sc.nextInt();
        int hasil = faktorial(n);
        System.out.println("Faktorial dari "+n+" adalah: "+hasil);
        sc.close();
    }
}
