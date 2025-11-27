import java.util.*;
class complex
{
    double real;
    double imag;
    void setdata(double r,double i)
    {
        real=r;
        imag=i;
    }
    complex add(complex c2)
    {
        complex temp=new complex();
        temp.real=real+c2.real;
        temp.imag=imag+c2.imag;
        return temp;

    }
    void display()
    {
        System.out.println(real +"+" + imag+"i");
    }

    public static void main(String[] args)
    {
        
        complex c1=new complex();
        complex c2=new complex();
        complex c3;
        c1.setdata(3.5,2.5);
        c2.setdata(1.5,4.5);
        c3=c1.add(c2);
        c3.display();
    }    


}