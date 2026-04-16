import java.util.Scanner;

public class hello{
    public static void main(String[] args) {
        // String nama="zahra";
        // String alamat="malang pakisaji";
        // int usia=15;
        // char jeniskelamin='p';
        // double beratbadan=53.00;

        // System.out.println("Nama: "+nama);
        // System.out.println("Alamat: "+alamat);
        // System.out.println("usia: "+usia);
        // System.out.println("jenis_kelamin: "+jeniskelamin);
        // System.out.println("berat_badan: "+beratbadan);


        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.println("Masukkan Nama: ");
        String nama= input.nextLine();
        System.out.println("Masukkan Usia: ");
        int usia = input.nextInt();
        System.out.println("Masukkan Jenis Kelamin: ");
        char jeniskelamin = input.next().charAt(0);


        System.out.println("Selamat datang, "+nama);
        System.out.println("Usia: "+usia);
        System.out.println("Jenis Kelamin: "+jeniskelamin);

    } 
}