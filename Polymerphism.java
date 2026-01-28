



//similar to the multilevel inheritance
class animal{
    public void myanimal(){
        System.out.println("all the animal are in holymary institute only");
    }

}
class dog extends animal{
public void myanimal(){
        System.out.println("all the animal ");
    }

}
class cat extends animal{
public void myanimal(){
        System.out.println(" in holymary institute only");
        super.myanimal();//super keyword is used to access the above information.
        
    }

}
//create an object to the class
class main{
    public static void main(String[] args) {
        cat a= new cat();
        dog b = new dog();
        animal c =new animal();
        a.myanimal();
        


        

    }
}

