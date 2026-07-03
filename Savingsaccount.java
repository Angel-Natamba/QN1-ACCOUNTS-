public class Savingsaccount Account{
    private  double rate;
    public Savingsaccount(String accountno,double opening,double rate ){
        super(accountno,opening);
        this.rate=rate;
    }
    public boolean withdraw(double amount){
        if(amount>0 &&(this.balance-amount)>=0)
    {
    this.balance-=amount;
    return true;
    }
    return false;

    public void addinterest(){
        double interest=this.balance*(this.rate/100.0);
        this.balance+=interest;
    }
    
}