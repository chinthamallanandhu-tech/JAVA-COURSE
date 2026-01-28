/*
control statements are classified into 3 types they are
 1.conditional statement
    if:
    if else
    if else if
    nested if
    switch statement
2.looping statements
   for loop
   while loop
   do while loop
3.jumping statements
   break
   return
   continue

 */
public class controlstatements {
    public static void main(String[] args) {
        
  /*if statement:
   syntax:
               if(condition){
                  statement;//if condition is true statement wil be executed
               }
                

   int x = 30;
   int y = 20;
   
   if (x+y>30) {
    System.out.println("x+y is greater than 30");//output:x+y is greater than 30
    
   }*/


  /* if else statement
       syntax:  if(condition){
                     statement1;// if condition is true
                   }
                     else{
                     statement2;//if condition is false
                     }
      

    /*int a = 20;
    int b = 30;
    if(a+b>60){
      System.out.println("a+b is greater than 60");
    }
    else{
      System.out.println("a+b is not greater than 60");
    }
      //output: a+b is not greater than 60
   */
   
/*if else if:here it was having single if condition and single 
else condition but multiple else if conditions.
syntax:
    if(condition){
      statement1;
      } 
      else-if(condition2){
        statement2;
        }
      else{
      statement3;
      }

 
   


   int a = 20;
    int b = 30;
    if(a + b > 60){
      System.out.println("a+b is greater than 60");
    }
    else if (a + b > 30) {
      System.out.println("a+b is not greater than 30");
    }
     else {
       System.out.println("numbers");
    }
       */


  //nested if
      /*here inside one if statement we are having another if statement
        but we are having only one else statement. 
        syntax:
          if(condition){
           statement1;
          } 
           if(condition2){
            statement2;
          }
            else{
            stetement3;
            
       
     int a = 8;
     int b = 28;
     if(a<b){
      System.out.println("here a is lessthan b");
     }
     if(a>b){
      System.err.println("here a is greater than b");
     }
     else{
      System.out.println("a and b are the numbers");
     }
      output:
      here a is less than b
      a and b are the numbers
      */
/*switch cae:
    in java we are having multiple block in that we are picking one block
     is called as the switc case  
     syntax:
        switch(expression){
        case value 1;
        break;
        case value 2;
        break;
        case value 3;
        break;
        default:
        code  to be executed if all cases are not matches;
        } 
 */
          int number = 10;
          switch(number){
             case 1:
             System.out.println("case 1");
             break;
            
            case 2:
            System.out.println("case 2");
            break;
            case 10:
            System.out.println("number 10");
            break;
            default:
            System.out.println("this is a number in switch case");
          }


      









   }
}