import java.util.Scanner;

public class RataNilai {
    public static void main(String[] args) {
        int i=1, jumlahSiswa, Nilai, Totalnilai=0;
        double rataRata;

        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan Jumlah siswa: ");
        jumlahSiswa = s.nextInt();

         while (i<=jumlahSiswa){
            System.out.println("Masukkan nilai siswa "+i);
            Nilai = s.nextInt();
            Totalnilai+=Nilai;
            i++;
        }
        

        rataRata=Totalnilai/jumlahSiswa;
        System.out.println("Total Nilai dari "+jumlahSiswa+":"+Totalnilai);
        System.out.println("Rata-Rata: "+rataRata);
        }
    }
