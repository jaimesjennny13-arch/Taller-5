/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication3;

import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class JavaApplication3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ejercicio5() ;
    }
    public static void ejercicio5() {
       int b1 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero"));
    int b2 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero"));
    int b3 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero"));

    if (b1 == b2 + b3) {
    
        JOptionPane.showInternalMessageDialog(null, 
            "el numero " + b1 + " es el resultado de la suma de " + b2 + " y " + b3);

    } else if (b2 == b1 + b3) {

        JOptionPane.showInternalMessageDialog(null, 
            "el numero " + b2 + " es el resultadp de la suma de " + b1 + " y " + b3);

    } else if (b3 == b1 + b2) {

        JOptionPane.showInternalMessageDialog(null, 
            "el numero " + b3 + " es el resultadp de la suma de " + b1 + " y " + b2);

    } else {

        JOptionPane.showMessageDialog(null, "Ninguno de los números es la suma de los otros dos.");
    } 
        
    }
    
}
