import java.util.Scanner;
public class Day96 {
    public static double persegi (double a){
        double luas = a*a;
        return  luas;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan ukuran sisi: ");
        double a = sc.nextDouble();
        double hasil = persegi(a);
        System.out.println("Luas Persegi: "+hasil);
        sc.close();
    }
}
