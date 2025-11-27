package SEE;
import CIE.*;
import java.util.*;
public class external extends personal{
    public int externalmarks[]=new int[5];
    Scanner in=new Scanner(System.in);
    public external(String name,String usn,int sem){
        super(name,usn,sem);
    }
    public void getSEEmarks(){
        for (int i=0;i<5;i++){
            externalmarks[i]=in.nextInt();
        }
    }
    
}