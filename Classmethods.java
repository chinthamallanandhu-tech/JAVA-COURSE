public class Classmethods {
    
    //inside the class we are having the methods.

    /*static void mymethod(){
        System.out.println("nandhu is a good girl");

    }
    public static void main(String[] args) {
        mymethod();//output:nandhu isagood girl
    }*/

    

    //access method with an objects
     
    static void breaks(){ //adding method to the class
        System.out.println("here the breaks are not working for the car");
    }
    static void speed(int maxspeed){
        //adding method to a class along witha the parameters
        System.out.println("car maxspeed:"+ maxspeed);
    }
     //accessing method within a object.
     public static void main(String[] args) {
         Classmethods mycars = new Classmethods();
     //call function
     mycars.breaks();
     mycars.speed(200);;
    
        
     }
    















}

