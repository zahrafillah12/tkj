import java.util.Scanner;

public class pembelianATK {
    public static void main(String[] args) {
        int pilihan, jumlah, harga=0, total, tempTotal=0;
        boolean ststusBeli=true;

        do{
            Scanner s = new Scanner(System.in);
            System.out.println("pilih barang yang ada beli");
            System.out.println("1.baju=50000\n2. celana=40000\n3. kemeja=60000");
            System.out.println("Masukkan pilihan barang(1/2/3)");
            pilihan = s.nextInt();
            System.out.println("jumlah beli");
            jumlah = s.nextInt();

            switch (pilihan) {
                case 1:
                    harga = 50000;
                    break;
                case 2:
                    harga = 40000;
                    break;
                case 3:
                    harga = 60000;
                    break;

                default:
                    break;    
            }
            total = harga*jumlah;
            tempTotal +=total;

            System.out.println("apakah anda beli lagi(ya/tidak)");
            String status = s.next();
            if(status.equals("tidak")){
                ststusBeli=false;
            }
        }while(ststusBeli);

        System.out.println("Total yang dibayarkan: "+tempTotal);
    }
    
}
