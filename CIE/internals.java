package CIE;
import java.util.*;
public class internals{
    Scanner in =new Scanner (System.in);
    public int internalmarks[]=new int[5];

    public void getinternalmarks()
    {
        for(int i=0;i<5;i++){
            internalmarks[i]=in.nextInt();
        }
    }
    
}
