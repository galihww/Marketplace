import java.util.Random;

public class Customer {
     //properties
     private String nik;
     private String nama_depan;
     String nama_belakang;
     String alamat;
     String telepon;
     private String email;
     int tahun_lahir; //(ddmmyy)
     int id_customer;
     private String password;

     //password minimal 6 karakter
     public void setPassword(String password) {
          if (password.isEmpty()) {
               Random random = new Random(); //generate random number
               int randomNumber = random.nextInt(900000) + 100000;
               this.password = String.valueOf(randomNumber);
          } else if (password.length() < 6) {
               System.out.println("Password minimal 6 karakter");
          }else{
               this.password = password;
          }
     }

     public String getPassword() {
          return password;
     }

     public String getEmail() {
          return email;
     }

     public void setEmail(String email) {
          //if(email.contains("@")==false){
          if(email.indexOf("@") == -1){
               System.out.println("Email tidak valid");
          }else {
               this.email = email;
          }
     }
     //overload constructor very simple
//     public Customer(String nama_depan) {
//          this.nama_depan = nama_depan;
//     }
//
//     //overload constructor moderate
//     public Customer(String nik, String nama_depan, String telepon, String email, int id_customer) {
//          this.nik = nik;
//          this.nama_depan = nama_depan;
//          this.telepon = telepon;
//          this.email = email;
//          this.id_customer = id_customer;
//     }
//
//     //full constructor
//     public Customer(String nik, String nama_depan, String nama_belakang, String alamat, String telepon, String email, int tahun_lahir, int id_customer) {
//          this.nik = nik;
//          this.nama_depan = nama_depan;
//          this.nama_belakang = nama_belakang;
//          this.alamat = alamat;
//          this.telepon = telepon;
//          this.email = email;
//          this.tahun_lahir = tahun_lahir;
//          this.id_customer = id_customer;
//     }

     public String getNik() {
          return this.nik;
     }

     public void setNik(String nik) {
          this.nik = nik;
     }

     public String getNama_depan() {
          return this.nama_depan;
     }

     public void setNama_depan(String nama_depan) {
          this.nama_depan = nama_depan;
     }

     public String getNama_belakang() {
          return nama_belakang;
     }

     public void setNama_belakang(String nama_belakang) {
          this.nama_belakang = nama_belakang;
     }

     public String getNama_lengkap() {
          return nama_depan + " " + nama_belakang;
     }

     public void printNama_lengkap() {
          System.out.println("Nama Lengkap: " + getNama_lengkap());
     }

     public String getAlamat() {
          return alamat;
     }

     public void setAlamat(String alamat) {
          this.alamat = alamat;
     }

     public String getTelepon() {
          return telepon;
     }

     public void setTelepon(String telepon) {
          this.telepon = telepon;
     }

     public int getTahun_lahir() {
          return tahun_lahir;
     }

     public void setTahun_lahir(int tahun_lahir) {
          this.tahun_lahir = tahun_lahir; //(ddmmyy)
     }

     public int getId_customer() {
          return id_customer;
     }

     public void setId_customer(int id_customer) {
          this.id_customer = id_customer;
     }

}
