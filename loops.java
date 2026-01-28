/* looping statements in java:
looping statements are used repeat the block of code
 how many times we want to do
===>there are 3 types of loops in java
  1.for loop
  2.while loop
  3.do while loop*/




  
public class loops {
    public static void main(String[] args) {


     //for loop   
        //it is used to run a block of code certain number of times
       /*  int n=10;
        for(int i=1;i <= n; ++i)
        {
            System.out.println("java is fun" +i );
        }*/

    //while loop
    /*it contnues the iteration until the condition is true.
       syntax:
            while(condition){
            //code to be executed
            }
    

    int i =0;
    while(i<5)
    {
        System.out.println(i);//i=0,1<5,2<5,3<5,4<5,5<5
       ++i;
    }
       */


       //do while loop
       /*first it check the condition ,if the condition it again executes if the condition is false .it stops executing
        */
      int i =0;
      do{
        System.out.println("nandhu");
        i++;

      }
      while(i<5);
        
    }
    
}
