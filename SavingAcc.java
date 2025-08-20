public class SavingAcc {
    public double balance;
    public String name;
    public double interestRate; // default 2%

    public void displayCustomer() {
        System.out.println("Nasabah : "+name);
        System.out.println("Saldo : " +balance);
        System.out.println("Bunga : "+interestRate);
      }
    public void deposit(int x) {
        if (x <= 0) {
            System.out.println("!Peringatan! Jumlah setoran harus positif!");
            return;
          }
          balance += x;
          System.out.println("Setoran : " +x+ " | "+"Saldo Sekarang : " +balance);
    }
    public void withdraw(double y) {
        if (y < 0) {
            System.out.println("!Peringatan! Jumlah penarikan tidak boleh negatif!");
            return;
        }
        balance -=y;
        System.out.println("Tarik : " +y+ " | "+"Saldo sekarang :" +balance);
    }
    // BUNGA BULANAN (Bunga dibayar pertahun = dibagi 12 bulan)
    public double calcInterest() {
        double interest = balance * interestRate / 12;
        balance += interest;

        System.out.println( "Bunga : " + interest+ " | " + "Saldo Akhir " +balance);
        return interest;
    }
        

 
    }

    
    
    

    
    
    

