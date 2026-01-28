/*Oops in java
  pillars of java
  1.class
  2.object
  3.encapsulation
  4,polymerphism
  5.data abstraction
 */


public class Oops {
   //create a class
      int x =5;
      int y =10;
 
    
    /*class:

    ==>a class is a blueprint of an object.
    ==>no memory allocation when class is declared.
    ==>and  a class was having a group of objects.
    ==>only one class can be declared at once.
    ==> no need to create a constructor when we create a object it will be automatically intialized.
    ==>methods defines the behaviour and action.
   syntax:
    public class classname{
        //type field
    type fieldname;
    }
    //constructor
    public classname(){
        //initialization code
    }
        //method (behaviors)
        public void methodname(){
        //method name
        }
    */
   /*object:
   ==>a object which it was having a physical entity.
   ==> it was having memory allocation when class(Or)object is declared
   ==>we can create n  number of objects in a class
    syntax:
    classname objectname = new classname();*/ 
      
    //create an object
   /*public static void main(String[] args) {
    Oops myobj =new Oops();
    System.out.println(myobj.x);//5    
    }  */


    //creating multiple objects but it was having only one class
    public static void main(String[] args) {
      //creating multiple objects
      Oops a = new Oops();
      Oops b = new Oops();
      Oops c = new Oops();
      System.out.println(a.y);
      System.out.println(b.x);
      System.out.println(c.x);
    }

    

  
  
  
  
  
  
  
  
  }


























