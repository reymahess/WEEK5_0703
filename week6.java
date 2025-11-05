import java.util.Scanner;

public class week6 {

    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        System.out.println("MENu");
        System.out.println("Persegi");
        System.out.println("Persegi Panjang");
        System.out.println("Exit");
        System.out.println("Masukkan Pilihan Anda");
        int pilihan = ns.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println("Luas Persegi");
                int luasP, sisi;
                System.out.println("Masukkan Sisi :");
                sisi = ns.nextInt();

                luasP = sisi * sisi;

                if (luasP > 50){
                    System.out.println("Besar");
                } else if (luasP > 25){
                    System.out.println("Sedang");
                } else {
                    System.out.println("Kecil");
                }
                break;
            case 2:
                System.out.println("Luas Persegi Panjang");
                int luasPP, panjang, lebar;
                System.out.println("Masukkan Panjang :");
                panjang = ns.nextInt();
                System.out.println("Masukkan Lebar :");
                lebar = ns.nextInt();

                luasPP = panjang * lebar;

                if (luasPP < 0 || luasPP > 200){
                    System.out.println("Error");
                } else if (luasPP > 50 && luasPP <= 200){
                    System.out.println("Besar");
                } else if (luasPP > 25 && luasPP < 51){
                    System.out.println("Sedang");
                } else{
                    System.out.println("Kecil");
                }
                break;
            case 3:
                break;
            default:
                System.out.println("Pilihan Valid");

                break;
        }
    }
}