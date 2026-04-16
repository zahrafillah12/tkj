import java.util.Scanner;

public class SeleksiKelas {
    public static void main(String[] args) {
        int pilihan;
        String kelas;

        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan Pilihan Kelas:");
        System.out.println("1. XRPL1/n2. XRPL2/n3. XRPL2/n3. XRPL3/n4. XRPL4/n5. XRPL5");
        pilihan = s.nextInt();

        switch (pilihan){
            case 1:
                 kelas= "XRPL 1";
                 break;
            case 2:
                 kelas= "XRPL 2";
                 break;
            case 3:
                 kelas= "XRPL 3";
                 break;
            case 4:
                 kelas= "XRPL 4";
                 break;
            case 5:
                 kelas= "XRPL 5";
                 break;
            default :
                 kelas = "Kelas tidak terdaftar";     
                
            }

            System.out.println("Kelas: "+kelas);
    }
    
}
