/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cws.passwords;
import java.util.Random;

/**
 *
 * @author kushi
 */
public class PasswordGenerator {
    
    
    public static String getPassword(){
        return  ""+ new Random().nextInt(10000);
    }
    
}
