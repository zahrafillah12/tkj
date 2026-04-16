public class tigajenisbuah {
    public static void main(String[] args) {
        int apel=10, jeruk=28, pisang=10;
        double hargaapel,hargajeruk,hargapisang;
        hargaapel = 5000;
        hargajeruk = 3000;
        hargapisang = 2000;
        double total, biaya;
        
        /*operator penugasan */
        apel+=10;
        jeruk+=2;
        pisang+=5;
        /*operator tigajenisbuah */
        total=apel+jeruk+pisang;
        total= (total*hargaapel)+(total*hargajeruk)+(total*hargapisang);

        System.out.println("jumlah buah yang tersedia =" +apel+ "+" +jeruk+ "+" +pisang+ "=");
        System.out.println("total harga yang diperoleh petani = Rp"+total);
        
    }
    
}
