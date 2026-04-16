import java.util.Scanner;

public class UjianAkhir {
    public static void main(String[] args) {
        String hasil,predikat,Keterangan;
        int nilai;

        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan predikat");
        predikat = s.nextLine();
        System.out.println("Masukkan keterangan");
        Keterangan = s.next();

        if(predikat.equalsIgnoreCase("100") ||predikat.equalsIgnoreCase("0")){
            System.out.println("hasil : (100-85 A) (84-70 B) (69-50 C) (49-40 D) (39-0 E)");
            hasil= s.next();
            if(predikat.equalsIgnoreCase("Masukkan nama")){
                System.out.println("Masukan Rata Rata nilai siawa: ");
                nilai = s.nextInt();
                if( nilai <=100 && nilai >=85 ){
                    predikat = "A";
                        Keterangan="Anda dinyatakan lulus";
                }else{
                if( nilai <=84 && nilai >=70 ){
                    predikat = "A";
                        Keterangan="Anda dinyatakan lulus";
                }else{
                }if( nilai <=69 && nilai >=50 ){
                    predikat = "C";
                        Keterangan="Anda dinyatakan lulus";
                }if( nilai <=49 && nilai>=40 ){
                    predikat = "D";
                        Keterangan="Anda dinyatakan tidak lulus";
                }if( nilai <=39 && nilai>=0 ){
                predikat = "E";
                        Keterangan="Anda dinyatakan tidak lulus";

                System.out.println("predikat "+predikat);
                System.out.println("anda dinyatakan");
                System.out.println("nilai "+nilai);        
                
                }
            }
        }
        
        }
    
    }
}

