class WrongAgeException extends Exception{
    public WrongAgeException(String msg){
        super(msg);
    }
}
class Father
{
    int fatherAge;
    Father(int age) throws WrongAgeException{
        if(age<0)
        {
            throw new WrongAgeException("Fathers age cannot be negative ");
        }
        fatherAge=age;
        System.out.println("Fathers age is "+fatherAge);

    }
}

class Son extends Father{
    int sonage;

     Son(int fatherAge,int sonAge) throws WrongAgeException{
        super(fatherAge);
        if(sonAge>=fatherAge){
            throw new WrongAgeException("sons age cannot be greater than or equal to fathers age");
        
        }
        if(sonAge<0)
            throw new WrongAgeException("sons age cannot be negative");
        sonage=sonAge;
        System.out.println("Sons age is "+sonage);
    }
}
    
    public class exception1 {
        public static void main(String args[])
        {
            try{
                Son s=new Son(40,20);

            }
            catch(WrongAgeException e){
                System.out.println("exception Caught "+e.getMessage());
            }

            try{
                Son s2=new Son(40,50);

            }
            catch(WrongAgeException e){
                System.out.println("exception Caught "+e.getMessage());

        }
    }
}


