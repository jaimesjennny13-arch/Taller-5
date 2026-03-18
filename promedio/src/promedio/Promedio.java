/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package promedio;

/**
 *
 * @author Usuario
 */
public class Promedio {
    
    public static void main(String[] args) {
        
      
    }
    
    public static void ejercicio1() {
        int n1 = Integer.parseInt(JOptionPane.showInputDialog("deme un numero"));
        int n2 = Integer.parseInt(JOptionPane.showInputDialog("deme un numero"));
        JOptionPane.showMessageDialog(null, "la suma es " + (n1 + n2));
    }

    public static void ejercicio2() {
        int n1 = Integer.parseInt(JOptionPane.showInputDialog("deme un numero"));
        int n2 = Integer.parseInt(JOptionPane.showInputDialog("deme un numero"));
        int n3 = Integer.parseInt(JOptionPane.showInputDialog("deme un numero"));
        int n4 = Integer.parseInt(JOptionPane.showInputDialog("deme un numero"));
        int n5 = Integer.parseInt(JOptionPane.showInputDialog("deme un numero"));

        JOptionPane.showMessageDialog(null, "el promedio es " + (n1 + n2 + n3 + n4 + n5) / 5);
    }

    public static void notas() {
        int x1 = Integer.parseInt(JOptionPane.showInputDialog("escribe la nota del parcial 1"));
        int x2 = Integer.parseInt(JOptionPane.showInputDialog("escribe la nota del parcial 2"));
        int x3 = Integer.parseInt(JOptionPane.showInputDialog("escribe la nota del parcial 3"));
        int x4 = Integer.parseInt(JOptionPane.showInputDialog("escribe la nota del quiz"));
        int x5 = Integer.parseInt(JOptionPane.showInputDialog("escribe la nota del proyecto"));
    
}
