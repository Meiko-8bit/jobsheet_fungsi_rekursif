import java.util.Scanner;

public class Tugas16 {
    static int jumlahRekursif(int n) {
        if (n == 1) {
            System.out.print("1");               
            return 1;
        } else {
            int hasil = jumlahRekursif(n - 1);
            System.out.print("+" + n);
            return hasil + n;
        }
    }

    static int jumlahIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            if (i > 1) {
                System.out.print("+");
            }
            System.out.print(i);
            total += i;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("N minimal 1.");
        } else {
            System.out.print("Rekursif : ");
            int totalRekursif = jumlahRekursif(n);
            System.out.println(" = " + totalRekursif);

            System.out.print("Iteratif : ");
            int totalIteratif = jumlahIteratif(n);
            System.out.println(" = " + totalIteratif);
        }
        sc.close();
    }
}
