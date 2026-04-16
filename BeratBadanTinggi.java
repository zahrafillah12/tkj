import java.util.Scanner;

public class BeratBadanTinggi {
    public static void main(String[] args){
        double BMI, beratbadan, tinggibadan;

        Scanner input = new Scanner(System.in);
        System.out.println("Menghitung BNI");
        System.out.println("Masukkan berat badan");
        beratbadan = input.nextDouble();
        System.out.println("Masukkan tinggi badan");
        tinggibadan = input.nextDouble();

        BMI=beratbadan/(tinggibadan*tinggibadan);
        System.out.println("BMI adalah: "+BMI);

    }
}    
    
    

