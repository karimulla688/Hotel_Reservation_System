
import java.lang.Runnable;
       class exit implements Runnable{

     public  void run()  {   // yes or  no ask

         // NOTE MUST CREATE  A THREAD OBJ DUE TO RUNNABLE WON'T HAVE START METHOD
          int n=5;
         System.out.print("Exiting . ");
          for(int i=0;i<n;i++){
              System.out.print(". ");
              try {
                  Thread.sleep(500);
              }catch (InterruptedException e){
                  System.out.println(e.getMessage());
              }
          }
         System.out.println();
         System.out.println("Successfully Exited");

     }


 }