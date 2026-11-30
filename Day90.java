public class Day90 {
        public static int total (int jumlah, int harga){
        return jumlah * harga;
    }
    public static void main(String[] args) {
        int hasil = total(12, 15000);
        System.out.println("Total harga: " + hasil);
    }
}
