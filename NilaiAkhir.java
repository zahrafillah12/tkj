import java.util.Scanner;

public class NilaiAkhir {
    public static void main(String[] args) {
        String nama;
        double NilaiTugas,NilaiUTS,NilaiUAS,NilaiAkhir;

        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama: ");
        nama = input.nextLine();
        System.out.println("Masukkan Nilai Tugas");
        NilaiTugas = input.nextDouble();
        System.out.println("Masukkan Nilai UTS");
        NilaiUTS = input.nextDouble();
        System.out.println("Masukkan Nilai UAS");
        NilaiUAS = input.nextDouble();

        // 30% Tugas,30% UTS,40% UAS
        NilaiAkhir =(0.3*NilaiTugas)+(0.3*NilaiUTS)+(0.4*NilaiUAS);
        System.out.println("Nilai akhir dari "+ nama+" adalah "+NilaiAkhir);



        

    }
    
}
