import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner go = new Scanner(System.in);
        
        double nMtk, nFisika, nBiologi;

        System.out.println("Masukkkan nilai Mtk:");
        nMtk = go.nextDouble();
     
        
        System.out.println("Masukkkan nilai Fisika:");
        nFisika = go.nextDouble();

    
        System.out.println("Masukkkan nilai Biologi:");
        nBiologi = go.nextDouble();

        if(nMtk == 90 || nFisika > 90){
            System.out.println("Anda Pintar");
        } else {
            System.out.println("Anda harus Belajar");
        }

        if(nMtk >= 90 && nBiologi != 90){
            System.out.println("Anda Pintar");
        } else {
            System.out.println("Anda harus Belajar");
        }
    }
}
