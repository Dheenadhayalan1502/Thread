
package hw1;

import java.util.logging.Level;
import java.util.logging.Logger;


public class Name1 extends Thread
{
    public void run()
    {
        try 
        {
            Thread.sleep(2000);
        } 
        catch (InterruptedException ex) 
        {
            Logger.getLogger(Name1.class.getName()).log(Level.SEVERE, null, ex);
        }
        System.out.println("DIWAKER");
        
    }
    
}
