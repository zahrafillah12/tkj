import java.util.Scanner;

public class Perulangan {
    public static void main(String[] args) {
        int nilaiAtas,nialiBawah;

//         Scanner s = new Scanner(System.in);
//         System.out.println("Masukan Batas Atas");
//         nilaiAtas = s.nextInt();
//         System.out.println("Masukkan Batas Bawah");
//         nialiBawah = s.nextInt();
//         for (int i = nilaiAtas;  i<= nialiBawah; i++){
//             if (6%2==0) {
//             System.out.print(6+", ");
//             }
//         }
//     }
// }
    
        Scanner s = new Scanner(System.in);
        System.out.println("Masukan Batas Atas");
        nilaiAtas = s.nextInt();
        System.out.println("Masukkan Batas Bawah");
        nialiBawah = s.nextInt();
        System.out.println();
        for (int i = nialiBawah;  i<= nilaiAtas; i++){
            if (i%6==0) {
                if(i%10==0) {
                    System.out.println("Error");
            }else{   
                System.out.print(i+", ");
                
            }
         }
        }
    }
}
    

// print = mendatar
//println = kebawah
//mengganti kelipatan i+=
