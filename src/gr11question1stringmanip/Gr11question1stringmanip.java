/*Contributor 03/03/21 question 1 of string manipulation exercise
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gr11question1stringmanip;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Gr11question1stringmanip {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int len = 0;
        String word = "";
        word = JOptionPane.showInputDialog("Enter a word");
        len = word.length();
        for (int i = len-1; i >= 0; i--) {
            System.out.println(word.charAt(i));
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
