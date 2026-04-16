import java.util.Scanner;

    public class TokoBuku {
        public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);
            
            int novel = 24;
            int ensiklopedia = 34;
            int kamus = 78;
            int pemrograman = 102;

            System.out.println("Selamat datang di program pelacakan buku");
            System.out.println("Genre buku yang tersedia: ");
            System.out.println("1 Novel");
            System.out.println("2 Ensiklopedia");
            System.out.println("3 kamus");
            System.out.println("4 Pemrograman");

            System.out.println("Masukkan nomer genre yang ingin ketersediaannya: ");
            int pilihan = scanner.nextInt();


            switch (pilihan) {
                case 1:
                    System.out.println("jumlah Novel: " + novel);
                    break;
                case 2:
                    System.out.println("jumlah Ensiklopedia: " + ensiklopedia);
                    break;
                case 3:
                    System.out.println("jumlah Kamus: " + kamus);
                    break;
                case 4:
                    System.out.println("jumlah Pemrograman: " + pemrograman);
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
            scanner.close();
            }
        }
    


            