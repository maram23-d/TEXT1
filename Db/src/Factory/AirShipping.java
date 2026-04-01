/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Factory;

/**
 *
 * @author Lamar
 */
public class AirShipping implements Shipping{
    
    @Override
    public double calculateCost() {
        return 150;
    }

    
}
