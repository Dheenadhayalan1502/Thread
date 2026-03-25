
package hw1;


public class Hw1 
{

    
    public static void main(String[] args) throws InterruptedException 
    {
        Name1 n1= new Name1();
        Name2 n2= new Name2();
        Name3 n3= new Name3();
        Name4 n4= new Name4();
        Name5 n5= new Name5();
        n1.start();
        n1.join();
        n2.start();
        n2.join();
        n3.start();
        n3.join();
        n4.start();
        n4.join();
        n5.start();
        n5.join();
        
        
        
        
        
        
    }
    
}
