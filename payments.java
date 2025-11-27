
interface payment
{
    boolean process(double amt);
}
class creditCard implements payment{
    public boolean process(double amt){
        if(amt>50000)
        {
            System.out.println("[CreditCard] failed: Rs. "+amt);
            return false;
        }
        else{
            System.out.println("[creditCard}payment Successfull: Rs."+amt);
            return true;
        }
    }
}
class Upi implements payment{
    public boolean process(double amt)
    {
        if(amt>100000)
        {
            System.out.println("Failed Transaction >limit");
            return false;
        }
        else {
            System.out.println("transaction successfull ");
            return true;
        }
    }
}
class payments{
    public static void main(String args[])
    {
        
        creditCard c=new creditCard();
        Upi u=new Upi();
        c.process(5000000);
        c.process(1000);
        u.process(1000000);
        u.process(4658);
    }
    
    
}
