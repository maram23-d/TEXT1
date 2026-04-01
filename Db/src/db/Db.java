
package db;

import Factory.Shipping;
import Factory.ShippingFactory;
import singloten.Shippinglogger;


public class Db {

    public static void main(String[] args) {
        Shipping shipping = ShippingFactory.createShipping("LAND");
        System.out.println(shipping.calculateCost());

    }
    
}
