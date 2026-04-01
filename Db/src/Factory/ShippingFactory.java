/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Factory;

/**
 *
 * @author Lamar
 */
public class ShippingFactory {
    
    public static Shipping createShipping(String type) {
        if (type.equals("LAND")) return new LandShipping();
        if (type.equals("AIR")) return new AirShipping();
        return null;
    }

}
