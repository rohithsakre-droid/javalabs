package CIE;

public class personal{
    public String name,usn;
    public int sem;
    public personal(String name,String usn,int sem){
        this.name=name;
        this.usn=usn;
        this.sem=sem;
    }
    public void display(){
        System.out.println("Name:"+name);
        System.out.println("USN: "+usn);
        System.out.println("SEM:"+sem);
    }
}
