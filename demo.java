 import java.util.*;
 abstract  class shape
 {  
    int dim1, dim2;
    shape(int a ,int b)
    {
        dim1=a;
        dim2=b;
    }
   abstract void printArea();
 }
 class Rectangle extends shape{
    Rectangle(int a,int b)
    {
        super(a,b);

    }
    void printArea()
    {
        System.out.println("Area of rectangle is "+(dim1*dim2));
    }

 }
 class triangle extends shape
 {
    triangle (int a,int b)
    {
        super(a,b);
    }
    void printArea()
    {
         System.out.println("Area of rtriangle is "+((0.5)*dim1*dim2));
    }
 }
 class circle extends shape
 {
    circle(int radius){
        super(radius,0);
    }
    void printArea(){
         System.out.println("Area of CIRCLE is "+(3.14*dim1*dim1));
    }
 }

 class demo{
    public static void main(String[] args)
    {   
        
        Rectangle r=new Rectangle(10,20);
        triangle t=new triangle(5,4);
        circle c=new circle(5);
        r.printArea();
        t.printArea();
        c.printArea();
    }
 }