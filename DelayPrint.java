
package hw2;


public class DelayPrint 

{
     public static void printWithDelay(String text) 
     {
        for (int i = 0; i < text.length(); i++) 
        {
            System.out.print(text.charAt(i));
            try 
            {
                Thread.sleep(300); 
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }
         System.out.println();
     }
     
    
}
