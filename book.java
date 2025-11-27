import java.util.*;
class book
{
    String name;
    String author;
    double price;
    int num_pages;




public book(String name,String author,double price,int num_pages)

{
    this.name=name;
    this.author=author;
    this.price=price;
    this.num_pages=num_pages;
}
public void setdetails(String name,String author,double price,int num_pages)
    {
    this.name=name;
    this.author=author;
    this.price=price;
    this.num_pages=num_pages;
    }
public String getname()
{
    return name;
    
}
public String getauthor()
{
    return author;
}
public double getprice()
{
    return price;
}
public int getpages()
{
    return num_pages;
}
public String toString()
{
    return("Name= "+name+" author="+author+"price= "+price+"number of pages ="+num_pages);
}

public static void main(String args[])
{
    Scanner in =new Scanner(System.in);
    System.out.println("enter the number of books\n");
    int n=in.nextInt();
     book[] books=new book[n];
    for(int i=0;i<n;i++)
    {   System.out.println("enter the details of book "+(i+1));

        System.out.println("Name= ");
        String name=in.nextLine();
        if(i==0){
        in.nextLine();
        }
        System.out.println("Author= ");
        String author=in.nextLine();

        System.out.println("price= ");
        double price=in.nextDouble();

        
        
        System.out.println("Number of pages =");
        int num_pages=in.nextInt();
        in.nextLine();
        books[i]=new book(name,author,price,num_pages);
    }
    for(int i=0;i<n;i++)
    {
        System.out.println("Book "+(i+1)+"= "+books[i]);
    }
}
}