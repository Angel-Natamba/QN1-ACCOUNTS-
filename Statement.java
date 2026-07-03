public interface Statement{
    Striing generateStatement();
}


public abstract class Account implements Statement{
    protected String accountNo;
    protected double balance;
    public Account(String accountNo,double opening){
        this.accountNo=accountNo;
        this.balance=opening;
    }
    public void deposit(double amount){
        balance+=amount;
    }
    public abstract boolean withdraw(double amount);
    public double getBalance(){
        return balance;
    }

    public String generatesStatement(){
        return "Account No:"+accountNo+"\nBalance:"+balance;
    }
}