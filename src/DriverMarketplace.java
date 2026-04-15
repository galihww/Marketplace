import javax.swing.*;

public class DriverMarketplace {
    public static void main(String[] args) {

        Customer cust = new Customer();
        cust.setNama_depan("Galih");
        cust.setNama_belakang("Wasis Wicaksono");
        cust.setEmail("galih.w.w@gmail.com");
        //cust.password = "1";
        cust.setPassword("");

        cust.printNama_lengkap();
        System.out.println(cust.getEmail());
        System.out.println(cust.getPassword());

        //password ="123", "maaf password anda kurang dari 6 char"
        //password = "", random password sampai 6 char
        //password = "123456", password yang sudah benar, tampilkan.

        //method untuk dekteksi "@" di email.

    }
}
