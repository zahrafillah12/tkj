import java.util.Scanner;

public class KakulatorSederhana {
    public static void main(String[] args) {
        int angka1, angka2, menu, hasil;
        System.out.println("Kakulator Sederhana");

        Scanner input = new Scanner(System.in);

        System.out.println("Pilih Menu: ");
        System.out.println("---------");
        System.out.println("1. Penjumlahan\n2. Pengurangan\n3. Perkalian\n4. Pembagiaan\n5.");

        menu = input.nextInt();

        System.out.println("Masukan angka pertama : ");
        angka1 = input.nextInt();
        System.out.println("Masukkan angka kedua : ");
        angka2 = input.nextInt();

        switch (menu) {
            case 1:
                hasil = angka1 + angka2;
                System.out.println("Hasil penjumlahan : "+hasil); 
                break;
            case 2:
                hasil = angka1 - angka2;
                System.out.println("Hasil penggurangan : "+hasil);
                break;
            case 3:
                hasil = angka1 * angka2;
                System.out.println("Hasil perkalian : "+hasil);
            case 4:
                hasil = angka1 / angka2;
                System.out.println("Hasil pembagian : "+hasil);            
            default:
                break;
        }

    }
    
}
