import java.util.Scanner;

public class TiketBioskop {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       int totalTiket =0;
       int[] tiketHarian = new int[7];

       for(int i = 0; i<7; i++){
        System.out.println("Masukkan jumlah tiket yang terjual di hari ke-" + (i + 1)+": ");
        tiketHarian[i] = input.nextInt();
        totalTiket += tiketHarian[i];
       }

       double rataRata = (double) totalTiket/ 7;

       System.out.println("Total tiket yang terjual selama seminggu: "+ totalTiket);
       System.out.println("Rata-rata tiket yang terjual per hari: "+ rataRata);
    }
    
}
