import java.util.Scanner;
public class Day99 {
    static boolean isPrima(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("Bilangan prima dari 1 sampai " + n + ":");
        for (int i = 1; i <= n; i++) {
            if (isPrima(i)) {
                System.out.print(i + " ");
            }
        }
        sc.close();
    }
}
