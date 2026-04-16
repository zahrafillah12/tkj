import java.util.Scanner;

public class Gaji {
    public static void main(String[] args) {
        String nama;
        double JamKerja,TarifKerja,Pajak,Gaji,JumlahAkhir;

        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama: ");
        nama = input.nextLine();
        System.out.println("Masukkan JamKerja");
        JamKerja = input.nextDouble(); 
        System.out.println("Masukkan TarifKerja");
        TarifKerja = input.nextDouble();
        
        Gaji = JamKerja*TarifKerja;
        Pajak = 0.1*Gaji;
        JumlahAkhir = Gaji-Pajak;
        System.out.println("Hasil Akhir Gaji dari "+nama+" adalah "+JumlahAkhir);


        
        
        

    
        
    }
}    



