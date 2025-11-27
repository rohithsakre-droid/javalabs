import java.util.*;

class quadractic
{
    public static void main(String[] args)
    {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the values of a,b,c \n");
        double a= in.nextDouble();
        double b=in.nextDouble();
        double c=in.nextDouble();
        double dis=(b*b)-(4*a*c);
        
        if(dis<0){
            System.out.println("The roots are imaginary");
            System.out.println((-(b/2*a))+ "+"+"i"+Math.sqrt(Math.abs(dis)));
            System.out.println((-(b/2*a))+ "-"+"i"+Math.sqrt(Math.abs(dis)));
        }
        else if (dis>0){
            System.out.println("the roots are real and distinct");
            double root1=(-b+Math.sqrt(dis))/(2*a);
            double root2=(-b-Math.sqrt(dis))/(2*a);
            System.out.println( root1);
            System.out.println(root2);
        }
        else{
            System.out.println("the roots are real and equal");
            double root=(-b+Math.sqrt(dis))/(2*a);
            System.out.println(root);
        }
    }
}