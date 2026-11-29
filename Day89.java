import java.util.Scanner;
public class Day89 {
    public static int total (int jumlah, int harga){
        return jumlah * harga;
    }
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        System.out.println("Jumlah barang: ");
        int jumlah = sc.nextInt();
        System.out.println("Harga per barang: ");
        int harga = sc.nextInt();
        int hasil = total(jumlah, harga);
        System.out.println("Total harga: " + hasil);
        sc.close();
    }
}
