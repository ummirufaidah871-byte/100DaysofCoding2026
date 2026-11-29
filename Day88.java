import java.util.Scanner;
public class Day88 {
        public static void cetakStruk (Scanner sc) {
            String namaBarang = sc.nextLine();
            int hargaAkhir = sc.nextInt();
        System.out.println("Barang: " + namaBarang + " | " + "Total bayar: " +"Rp" + hargaAkhir);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        cetakStruk(sc);
    }
}
