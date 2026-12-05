import java.util.Scanner;
public class Day95 {
    public static int perkalian (int b, int c){
        return b*c;
    }
    public static int pembagian (int b, int c){
        return b/c;
    }
    public static int penjumlahan (int b, int c){
        return b+c;
    }
    public static int pengurangan (int b, int c){
        return b-c;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int c = sc.nextInt();

        int hasil_perkalian = perkalian(b, c);
        int hasil_pembagian = pembagian(b, c);
        int hasil_penjumlahan = penjumlahan(b, c);
        int hasil_pengurangan = pengurangan(b, c);

        System.out.println("Hasil Perkalian: "+hasil_perkalian);
        System.out.println("Hasil Pembagian: "+hasil_pembagian);
        System.out.println("Hasil Penjumlahan: "+hasil_penjumlahan);
        System.out.println("Hasil Pengurangan: "+hasil_pengurangan);
        sc.close();
    }
}
