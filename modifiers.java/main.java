/*one class access another class.
public class main {
    public int a= 10;
    public String name ="nandhu";
    public float number = 2.00f;
} */
 //private class
 //code is accesable within the class
 /*public class main {
    public int a= 10;
    public String name ="nandhu";
    public float number = 2.00f;
    public static void main(String[] args) {
        main myobj =new main();
        System.out.println("int"+myobj.a);
        System.out.println("string:"+myobj.name);
        System.out.println("myobj:"+myobj.number);
    }
 }*/

 //protected access modifier
public class main{
    protected int a =10;
    protected String name ="nandhu";
    protected float number =0.234f;
}
 class cat extends main{
    public static void main(String[] args) {
        main myobj =new main();
    System.out.println(+myobj.a);
    }

}


 