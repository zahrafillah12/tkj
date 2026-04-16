import java.util.Scanner;

//Driver Class
public class SiswaTester {
    public static void main(String[] args) {
    //String-->int-->double
    //     Scanner input = new Scanner(System.in);
    //     System.out.println("nama : ");
    //     String nama = input.nextLine();
    //     System.out.println("ID : ");
    //     int id = input.nextInt();
    //     System.out.println("IPK : " );
    //     double ipk = input.nextDouble();
    //     input.close();
    //     //membuat objek
    //     //namaClass namaObjek = new Constructor();
    //     Siswa Bella = new Siswa(5,  "Bella", 90);
    //     Siswa Zahra = new Siswa(35, "Zahra", 95);
    //     Siswa Nasya = new Siswa(26, "Nasya", 93);
    //     Siswa Lia = new Siswa(6, "Lia", 92);
    //     Siswa Sativa = new Siswa(31, "Sativa", 95);

    //     Bella.setID = 05;
    //     Bella.Nama = "Bella";
    //     Bella.ipk = 92;
    //     Zahra.id = 35;
    //     Zahra.nama = "Zahra";
    //     Zahra.ipk = 95;
    //     Nasya.id = 26;
    //     Nasya.nama ="Nasya";
    //     Nasya.ipk = 93;
    //     Lia.id = 06;
    //     Lia.nama ="Lia";
    //     Lia.ipk = 92;
    //     Sativa.id = 31;
    //     Sativa.nama ="Sativa";
    //     Sativa.ipk = 95;
        
    //     Bella.print();
    //     Zahra.print();
    //     Nasya.print();
    //     Lia.print();
    //     Sativa.print();
           

           Siswa nasya = new Siswa(1,"Nasya", 80);
           Siswa zahra = new Siswa(2, "Zahra", 95);
           nasya.print();
           zahra.print();
           //membandingkan ipk 2 objek
           if (nasya.getIpk() > zahra.getIpk()) {
              System.out.println("IPK Nasya lebih besar");
           }else{
               System.out.println("IPK zahra lebih besar");  
           }

           //Nilai diatas 70 lulus
           if (nasya.getIpk() >= 70) {
               System.out.println("lulus");
            }else{
                System.out.println("tidak lulus");  
           if (zahra.getIpk() >= 70) {
               System.out.println("lulus");
            }else{
                System.out.println("tidak lulus");  
            }

            //operator AND
            if (nasya.getIpk() >= 70 && zahra.getNama().equalsIgnoreCase("nasya")) {
                System.out.println("benar");
            }else{
                System.out.println("salah");
            if (zahra.getIpk() >= 70 && zahra.getNama().equalsIgnoreCase("zahra")) {
                System.out.println("benar");
            }else{
                System.out.println("salah");
            }    
        }
    }
}

}
