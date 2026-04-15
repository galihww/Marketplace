public class Calculator {
    double pajak = 0.05; //dalam persen
    int tip = 2000; //dalam rupiah
    Customer cust;
    
    double calculate(int harga){
        return harga+ (harga * pajak) + tip;
    }

    Customer getCustomer(Customer c){ //Method untuk mengambil data customer
        return cust;
    }
}
