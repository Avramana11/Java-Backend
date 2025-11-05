package singletonDesignPattern;

public class Logging {

    public static Logging instance; //Lazy initialization
//    public static Logging instance = new Logging(); //Eager initialization

    private Logging(){

    }

    public static Logging getInstance(){
        if(instance == null){
            instance = new Logging();
        }
        return instance;
    }

    public void printmessage(String msg){
        System.out.println("msg is "+msg);
    }
    public static void main(String[] args) {
        Logging logging = Logging.getInstance();
        logging.printmessage("Hello");
    }
}
