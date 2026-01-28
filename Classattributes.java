public class Classattributes {
    //class is a blueprint of an object.
    //here x is the attribute .a class can contain multiple attributes and methods
    String a = "nandhu";
    String b ="pandu";
    int x =20;
   


    //object
    public static void main(String[] args) {
       /*  Classattributes a = new  Classattributes();
        System.out.println(a.x);
     output:10*/
    

     //accessing the attributes.
     //using(.)we areaccessing the attributes

     /*Classattributes a = new  Classattributes();
     Classattributes b = new  Classattributes();
     System.out.println(a.x);
     System.out.println(b.y); output :10,20 */


     

     //we canalso modify the attributes.if we doesnt gave the attribute value in the class.we can modify it and give the value in the obj

      /*  Classattributes a = new  Classattributes();
       a . x =200;
       System.out.println("modify the attributes:" + a.x);
       output: modify the attributes:200*/



     //override the attributes
      /*Classattributes a = new  Classattributes();
       a.x=20;
       System.out.println("override the attributes:" + a.x);*/




       //multiple attributes:using one class we can create multiple attribute
       Classattributes x = new Classattributes();
      Classattributes y = new Classattributes();
      
      System.out.println("name:"+x.a);


     










    }













}
