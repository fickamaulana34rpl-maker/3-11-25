import java.util.Scanner;

public class UKL1GanjilGenap {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka;
        
        System.out.println("Masukkan sebuah bilangan: ");
        angka = input.nextInt();

        if (angka % 2 == 0) {
            System.out.println("Bilangan "+ angka + "adalah bilangan genap.");
        }else {
            System.out.println("Bilangan "+ angka + "adalah bilangan ganjil.");
        }
        input.close();
     }
}
