import java.util.Scanner;

public class dailytask {

    public static void main(String[] args) {
        double nLuas, nKeliling, nAlas, nTinggi, nSisiA, nSisiB, nSisiC;
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Alas:");
        nAlas = input.nextDouble();

        System.out.println("Masukkan Tinggi");
        nTinggi = input.nextDouble();

        System.out.println("Masukkan Sisi A:");
        nSisiA = input.nextDouble();

        System.out.println("Masukkan Sisi B:");
        nSisiB = input.nextDouble();

        System.out.println("Masukkan Sisi C:");
        nSisiC = input.nextDouble();

        nKeliling = nSisiA + nSisiB + nSisiC;

        nLuas = 0.5 * nAlas * nTinggi;

        System.out.println("Luas =" +nLuas);
        System.out.println("Keliling =" +nKeliling);
        input.close();
    }
}