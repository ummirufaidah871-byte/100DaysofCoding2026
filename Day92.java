import java.util.Scanner;
public class Day92 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("contoh math.ceil(): ");
        double a = sc.nextDouble();
        System.out.print("contoh math.floor(): ");
        double b = sc.nextDouble();
        System.out.print("contoh math.round(): ");
        double c = sc.nextDouble();

        System.out.println("Setelah method math.ceil(): " + Math.ceil(a));
        System.out.println("Setelah method math.floor(): " + Math.floor(b));
        System.out.println("Setelah method math.round(): " + Math.round(c));
        sc.close();
    }
}
