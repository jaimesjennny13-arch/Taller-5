/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller2;

import javax.swing.JOptionPane; 

public class Taller2 {

    
    public static void main(String[] args) {
        
    ejercicio3();
    
    }
   
    public static void ejercicio1() {
        
        int e1 = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero (debe ser entero) "));
        
        if (e1 % 3 == 0){
            
        JOptionPane.showMessageDialog(null,"El numero " + e1 + " es multiplo de 3 ");
        
        }else {
            
            JOptionPane.showMessageDialog(null, "No es multiplo");
            
        }if (e1 >= 100 && e1 <= 200 ){
        
        JOptionPane.showMessageDialog(null, "El numero esta entre 100 y 200");
        
        }else {
            
            JOptionPane.showMessageDialog(null, "No esta en el rango");
            
        }
    }
    
    public static void ejercicio2() {
        
       int mes = Integer.parseInt(JOptionPane.showInputDialog("Digite el mes de nacimiento (1 - 12): "));
       
        switch (mes) {
            
            case 1 :
                
                if (mes == 1){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 19){
                    
                    JOptionPane.showMessageDialog(null, "Es capricornio");
                    
                    }else if (dia >= 20 && dia <= 31){
                    
                        JOptionPane.showMessageDialog(null, "Es acuario");
                        
                    }
                    
                }
                
       case 2 :
                
                if (mes == 2){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 18){
                    
                    JOptionPane.showMessageDialog(null, "Es acuario");
                    
                    }else if (dia >= 19 && dia <= 29){
                    
                        JOptionPane.showMessageDialog(null, "Es piscis");
                        
                    }
                    
                }
         case 3 :
                
                if (mes == 3){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 20){
                    
                    JOptionPane.showMessageDialog(null, "Es piscis");
                    
                    }else if (dia >= 21 && dia <= 31){
                    
                        JOptionPane.showMessageDialog(null, "Es ariess");
                        
                    }
                    
                }
                
         case 4 :
                
                if (mes == 4){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 19){
                    
                    JOptionPane.showMessageDialog(null, "Es Aries");
                    
                    }else if (dia >= 20 && dia <= 30){
                    
                        JOptionPane.showMessageDialog(null, "Es tauro");
                        
                    }
                    
                }
         case 5 :
                
                if (mes == 5){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 20){
                    
                    JOptionPane.showMessageDialog(null, "Es tauro");
                    
                    }else if (dia >= 21 && dia <= 31){
                    
                        JOptionPane.showMessageDialog(null, "Es geminis");
                        
                    }
                    
                }
         case 6 :
                
                if (mes == 6){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 20){
                    
                    JOptionPane.showMessageDialog(null, "Es geminis");
                    
                    }else if (dia >= 21 && dia <= 30){
                    
                        JOptionPane.showMessageDialog(null, "Es cancer");
                        
                    }
                    
                }
         case 7 :
                
                if (mes == 7){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 22){
                    
                    JOptionPane.showMessageDialog(null, "Es cancer");
                    
                    }else if (dia >= 23 && dia <= 31){
                    
                        JOptionPane.showMessageDialog(null, "Es leo");
                        
                    }
                    
                }
         case 8 :
                
                if (mes == 8){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 22){
                    
                    JOptionPane.showMessageDialog(null, "Es leo");
                    
                    }else if (dia >= 23 && dia <= 31){
                    
                        JOptionPane.showMessageDialog(null, "Es virgo");
                        
                    }
                    
                }
         case 9 :
                
                if (mes == 9){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 21){
                    
                    JOptionPane.showMessageDialog(null, "Es virgo");
                    
                    }else if (dia >= 22 && dia <= 30){
                    
                        JOptionPane.showMessageDialog(null, "Es libra");
                        
                    }
                    
                }
         case 10 :
                
                if (mes == 10){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 23){
                    
                    JOptionPane.showMessageDialog(null, "Es libra");
                    
                    }else if (dia >= 24 && dia <= 31){
                    
                        JOptionPane.showMessageDialog(null, "Es escorpio");
                        
                    }
                    
                }
         case 11 :
                
                if (mes == 11){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 21){
                    
                    JOptionPane.showMessageDialog(null, "Es escorpio");
                    
                    }else if (dia >= 22 && dia <= 30){
                    
                        JOptionPane.showMessageDialog(null, "Es sagitario");
                        
                    }
                    
                }
         case 12 :
                
                if (mes == 12){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 21){
                    
                    JOptionPane.showMessageDialog(null, "Es sagitario");
                    
                    }else 
                    
                        JOptionPane.showMessageDialog(null, "Es capricornio");
                        
                    }
                    
                }  
        }
        
    }
        
    public static void ejercicio3() {
        
    float c1 = Float.parseFloat(JOptionPane.showInputDialog("Escriba el valor del producto: "));

    float c2 = Float.parseFloat(JOptionPane.showInputDialog("Digsite el porcentaje (%): "));
        
    JOptionPane.showMessageDialog(null, "El valor a pagar del producto es: "+ ((c1)- (c1 * c2/100)));
        
    }
    
    public static void ejercicio4() {
        
        float num1 = Float.parseFloat("Digite un número: ");
        float num2 = Float.parseFloat("Digite un número: ");
        float num3 = Float.parseFloat("Digite un número: ");
        
        if (num1)
    
        
    }   


