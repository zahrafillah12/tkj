
public class Siswa {
    //variabel
    private int id;
    private String nama;
    private double ipk;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getIpk() {
        return this.ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    //Constructor
    public Siswa() {
        id = 0;
        nama = "kosong";
        ipk = 0.0;
    }
     //Constructor
     public Siswa(int i, String n, double k) {
        id = i;
        nama = n;
        ipk = k;
    }

     //Gentter --> untuk mmengambil nilai var
     public int getID() {
        return id;
     }

    //setter --> untuk menggubah nilai var
    public void setID(int id){
        //variabel = paramenter
        this.id = id;
    }

    //Menthod -->
    public void print() {
        System.out.println("ID : "+ id);
        System.out.println("Nama : "+ nama);
        System.out.println("IPK : "+ ipk);
 }
}    

