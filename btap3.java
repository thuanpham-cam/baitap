/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LEC_5;
import java.util.*;
/**
 *
 * @author LENOVO
 */
public class btap3 {
    public static void main(String[] args) {
        Random rd = new Random();
        int num = rd.nextInt(80-3+1)+3;
        System.out.println("So ngau nhien: " + num);
        if (num % 2 == 0) {
         System.out.println(" day la so chan ");   
        } else {
             System.out.println(" day la so le");
        }
    }
    
}
