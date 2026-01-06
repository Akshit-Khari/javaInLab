interface BankAccount{
    void Name();
    void AccountNumber();
}

interface Loan{
    void LoanType();
    void InterestRate();
}

class Account implements BankAccount , Loan{
    public void Name(){
        System.out.println("Account holder name is jaya");
    }
    public void AccountNumber() {
        System.out.println("Account number is 1126071220");
    }
    public void LoanType(){
        System.out.println("Laon type is home Laon");
    }
    public void InterestRate(){
        System.out.println("Interest rate is 8%");
    }
}

public class Bank {
    public static void main(String[] args){
        Account myAccount = new Account();
        myAccount.Name();
        myAccount.AccountNumber(); 
        myAccount.LoanType();
        myAccount.InterestRate();
    }
}