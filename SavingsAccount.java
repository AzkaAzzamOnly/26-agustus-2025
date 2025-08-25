public class SavingsAccount {
    public double balance;
    public double InterestRate = 0.01;
    public String name;
    public void deposit(int x){
        balance += x;
    }

    public void displayCustomer () {
        System.out.println("Customer "+name);
        System.out.println("Balance "+balance);
        System.out.println("Rate "+InterestRate);

    }
    public double calcInterest(){
        double interest = balance * InterestRate / 12;
        return interest;
    }
}
    

