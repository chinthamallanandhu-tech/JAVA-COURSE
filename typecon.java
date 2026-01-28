/*type conversions was classified into 2 type
  1.widening(automatic).it was having no loss of data.converts small dtatype to big datatype
  2.narrowing.it was having loss of data.converts big datatype to small datatype.

 */
public class typecon {
    public static void main(String[] args) {
       
        /* 
         int myint =10;
         double mydouble = myint;
         system.out.println(myint);
         system.out.println(mydouble);
         */

       //widening small datatype to big datatype
          int a =10;
         double b = a;//converts int--->double
         System.out.println(a);//10
         System.out.println(b);//10.0

         //narrowing
          double mydouble=28.723d;
          int myint=(int)mydouble;//coverts big to small
          System.err.println(myint);//28
          System.out.println(mydouble);//28.723




        
    }
    
}
