import java.util.*;
class account{

    String customername;
    int accno;
    String acctype;
    double balance;

    Scanner in =new Scanner(System.in);

    void getaccdetails()
    {
        System.out.println("Enter customer name\n");
        customername=in.nextLine();
        System.out.println("enter account number\n");
        accno=in.nextInt();
        System.out.println("enter Account Type(Savings/current)\n");
        acctype=in.nextLine();
        in.nextLine();
        System.out.println("enter account balance\n");
        balance=in.nextDouble();

    }
    void deposit()
    {
        System.out.println("enter the amount to be deposited\n");
        double amt=in.nextDouble();
        balance+=amt;
        System.out.println("Amount deposited successfully\n");

    }
    void displayBalance()
    {
        System.out.println("---------ACCOUNT DETAILS---------\n");
        System.out.println("customer name "+customername);
        System.out.println("Account number "+accno);
        System.out.println("Account type "+acctype); in.nextLine();
        System.out.println("Balance "+balance);

    }

}

class savsacc extends account
{
    double intrestrate=0.07;
    void compoundInt(){
        double intrest=balance*intrestrate;
        System.out.println("Intrest of Rs. "+intrest+" added to your account ");

    }
    void withdraw()
    {
        System.out.println("enter the amount to be withdrawn ");
        double amt=in.nextDouble();
        if(amt>balance){
            System.out.println("insufficient balance ");
        }
        else{
            balance-=amt;
        }
        System.out.println("Withdrawn successfully \n new balance= "+balance);


    }
}
class curracc extends account
{
    double minbal=5000;
    double penalty=500;
    void withdraw()
    {
        System.out.println("enter the amount to be withdrawn ");
        double amt=in.nextDouble();
        if(amt>balance)
        {
            System.out.println("Insufficient balance ");
        }
        else{
            balance-=amt;
            if(balance<minbal){
                System.out.println("penalty of 500 charged (Balance less than minimum balance)");
                balance-=penalty;
                System.out.println("new balance is = "+balance);

            }
            else {
                System.out.println("new balance is "+balance);
            }
            }
        }
    void chequebookfacility()
        {
            System.out.println("Check book facility is available for currnet account ");

        }
    }
 class Bank {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        
        System.out.println("Enter account type (SAVINGS/CURRENT): ");
        String type = in.nextLine();


        

        if((type).equalsIgnoreCase("SAVINGS"))
        {
            savsacc s=new savsacc();
            s.getaccdetails();
            s.deposit();
            s.compoundInt();
            s.withdraw();
            s.displayBalance();
        }
        else if((type).equalsIgnoreCase("CURRENT"))
        {
            curracc c=new curracc();
            c.getaccdetails();
            c.deposit();
            c.withdraw();
            c.chequebookfacility();
            c.displayBalance();
        }
    }
 }