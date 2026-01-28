/*inheRITANCE:one object acquires all the behaviour,methods and varaiables from its parent class
 Types of Inheritance:
 1.single inheritance.
 2.multilevel in heritance
 3.hierachical inheritance.
 4.multiple level inheritance.
 5.hybrid inheritance.*/
 
 
 /*single inheritance:one class inherits from one parent class.
 mutilevel inheritance:it was having the intermediatory in between the parent class and the child class.
 hierachy inheritance:for one base inheritance we are having multiple child inheritance.
 multiple inheritance:for two bases we are having only one class child .
 hybrid inheritance:combining two different inheritance
 */

//single inheritance

/*class parent{//create a class
    public  void inheritance1(){//create a method1
        System.out.println("nandhu");
    }
}
class child extends parent{
    public void inheritance2(){
        System.out.println("for");


    }
    
}

//lets create an object to the class
 public class Inheritance{
    public static void main(String[] args) {
        child a = new child();
        a.inheritance1();
        a.inheritance2();//output:nandhu,pandu
            }

 }*/

 //multilevel inheritance:

 /*class parent1{ //create a class
    public  void inheritance1(){//create a method1
        System.out.println("nandhu");
    }
}
class parent2 extends parent1{
    public void inheritance2(){
        System.out.println("is a");
    }
}
 class child  extends parent2 {
    public void inheritance3(){
        System.out.println("good girl");
    }
}

//lets create an object to the class
 public class Inheritance{
    public static void main(String[] args) {
        child a = new child();
        a.inheritance1();
        a.inheritance2();
        a.inheritance3();//output:nandhu,pandu
            }

 } */



 //hierachical inheritance:
/*class a { //create a class
    public void inheritance1(){ //create amethod1()
        System.out.println("nandhu");
    }
}
class b extends a{
   public void inheritance2(){ //method2()
    System.out.println("manoj");
   }
}
class c extends a{
   public void inheritance3(){//method3()
    System.out.println("nandhu1");
   }
}
class d extends a{
   public void inheritance4(){//method4()
    System.out.println("nandhu2");
   }
}

//lets create an object to the class
public class Inheritance {
     public static void main(String[] args) {
        b x =new b();
        x.inheritance1();
        x.inheritance2();

        c y = new c();
        y.inheritance1();
        y.inheritance3();
        
        d z = new d();
        z.inheritance1();
        z.inheritance4();
        

     }//OUTPUT:nandhu,manoj,nandhu1,nandhu2
}*/


    // THIS KEYWORD:
    /*This keyword is also called as the referal varaiable
      it is used to invoke current class varaiable
      it is used to invoke the current class method()
      this can invoke current class constructor.
      this is used for code clarity but it makes hard to read the code.
      syntax:
       this.datamember;
       this.method();

     */
      //to invoke the current instance variable
    /*  class student{ //create a class
        int rollno;
        String name;
        float fee;
        
        student(int rollno,String name,float fee){
            this.rollno=rollno;
            this.name=name;
            this.fee=fee;
        }
        void Display(){
            System.out.println(+rollno+" "+name+" "+fee );
        }
    }
    public class Inheritance{
        public static void main(String[] args) {
            student s1 =new student(111,"pandu",500f);
            s1.Display();
        }
    }*/
            





// this: to invoke current class method  
 /* *  class student{
      public void mymethod1(){
         System.out.println("nandhu");

     }
    public void mymethod2(){
        System.out.println("Daddy");
        //here i use the "this" method 
        //here we use the call function to store the value
        this.mymethod1();
     }
    }
        //create an object to the class
        class Inheritance{
            public static void main(String[] args) {
                student a=new student();
                a.mymethod2();
            
        
     }
   }*/

//accessing the attributes
class thiskeyword{
    int x;//create variable x;
    //using the parameters inthe method()
    public thiskeyword(int x){
        this.x=x;
    }
}
//create an object to the class
class Inheritance{
    public static void main(String[] args) {
        thiskeyword a =new thiskeyword(12);
        System.out.println("value of x:"+a);
    
    }
}
