
package singloten;


public class Shippinglogger {
    
    private static Shippinglogger instance;

    public Shippinglogger() {
    }
    
    public static Shippinglogger getInstance(){
        if(instance == null){
            instance = new Shippinglogger();
        }
        
        return instance;
    }
    
    public void log(String message ){
        System.out.println("LOG:" + message);
    }
}
