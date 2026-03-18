/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallercito2;

import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class Tallercito2 {

   
    public static void main(String[] args) {
        
        ejercicio4();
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
                    
                    }else
                    
                        JOptionPane.showMessageDialog(null, "Es acuario");
                        
                    }
                    
                
                
       case 2 :
                
                if (mes == 2){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 18){
                    
                    JOptionPane.showMessageDialog(null, "Es acuario");
                    
                    }else
                    
                        JOptionPane.showMessageDialog(null, "Es piscis");
                        
                    }
                    
                
         case 3 :
                
                if (mes == 3){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 20){
                    
                    JOptionPane.showMessageDialog(null, "Es piscis");
                    
                    }else
                    
                        JOptionPane.showMessageDialog(null, "Es ariess");
                        
                    }
                    
                
                
         case 4 :
                
                if (mes == 4){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 19){
                    
                    JOptionPane.showMessageDialog(null, "Es Aries");
                    
                    }else 
                    
                        JOptionPane.showMessageDialog(null, "Es tauro");
                        
                    }
                    
                
         case 5 :
                
                if (mes == 5){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 20){
                    
                    JOptionPane.showMessageDialog(null, "Es tauro");
                    
                    }else
                   
                        JOptionPane.showMessageDialog(null, "Es geminis");
                        
                    }
                    
                
         case 6 :
                
                if (mes == 6){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 20){
                    
                    JOptionPane.showMessageDialog(null, "Es geminis");
                    
                    }else 
                    
                        JOptionPane.showMessageDialog(null, "Es cancer");
                        
                    }
                    
                
         case 7 :
                
                if (mes == 7){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 22){
                    
                    JOptionPane.showMessageDialog(null, "Es cancer");
                    
                    }else
                    
                        JOptionPane.showMessageDialog(null, "Es leo");
                        
                    }
                    
                
         case 8 :
                
                if (mes == 8){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 22){
                    
                    JOptionPane.showMessageDialog(null, "Es leo");
                    
                    }else 
                    
                        JOptionPane.showMessageDialog(null, "Es virgo");
                        
                    
                    
                }
         case 9 :
                
                if (mes == 9){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 21){
                    
                    JOptionPane.showMessageDialog(null, "Es virgo");
                    
                    }else 
                    
                        JOptionPane.showMessageDialog(null, "Es libra");
                        
                    
                    
                }
         case 10 :
                
                if (mes == 10){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 23){
                    
                    JOptionPane.showMessageDialog(null, "Es libra");
                    
                    }else 
                    
                        JOptionPane.showMessageDialog(null, "Es escorpio");
                        
                    
                    
                }
         case 11 :
                
                if (mes == 11){
                    
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Escriba el día de nacimiento: "));
                    
                    if (dia >=1 && dia <= 21){
                    
                    JOptionPane.showMessageDialog(null, "Es escorpio");
                    
                    }else 
                    
                        JOptionPane.showMessageDialog(null, "Es sagitario");
                        
                    
                    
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
        
    
        
    public static void ejercicio3() {
        
    float c1 = Float.parseFloat(JOptionPane.showInputDialog("Escriba el valor del producto: "));

    float c2 = Float.parseFloat(JOptionPane.showInputDialog("Digsite el porcentaje (%): "));
        
    JOptionPane.showMessageDialog(null, "El valor a pagar del producto es: "+ ((c1)- (c1 * c2/100)));
        
    }
    
    public static void ejercicio4 () {
        
        int num1 = Integer.parseInt(JOptionPane.showInputDialog("Digite un número entero: "));
        int num2 = Integer.parseInt(JOptionPane.showInputDialog("Digite un número entero: "));
        int num3 = Integer.parseInt(JOptionPane.showInputDialog("Digite un número entero: "));
        
        int mayor ;
        
        if (num1 >= num2 && num1 >= num3) {mayor = num1;
        
       } else if (num2 >= num1 && num2 >= num3) {mayor = num2;
        
       } else {mayor = num3;
       
    }
    int menor, medio;
    
    if (num1 <= num2 && num1 <= num3) {menor = num1;
    
        if (num2 <= num3) {medio = num2;
        
        } else {medio = num3;
        
        }
    } else if (num2 <= num1 && num2 <= num3) {menor = num2;
    
        if (num1 <= num3) {medio = num1;
        
        } else {medio = num3;
        
        }
    } else {menor = num3;
    
        if (num1 <= num2) {medio = num1;
        
        } else {medio = num2;
        
        }
    }
    
    JOptionPane.showMessageDialog(null,"El mayor es: " + mayor +" Ordenados de menor a mayor: " +menor + ", " + medio + ", " + mayor);
        
    }   

public static void ejercicio5() {

    int dia = Integer.parseInt(JOptionPane.showInputDialog("Digite el dia: "));
    int mes = Integer.parseInt(JOptionPane.showInputDialog("Digite el mes: "));
    int año = Integer.parseInt(JOptionPane.showInputDialog("Digite el año: "));

    switch (mes) {

        case 1:
            
            if (dia < 31) {dia++ ;
            
            } else {dia = 1 ; mes = 2;
            
            }
            
            break;

        case 2:
            
            if (dia < 28) { dia++ ;
            
            } else { dia = 1 ; mes = 3 ;
            
            }
            
            break;

        case 3:
            
            if (dia < 31) { dia++ ;
            
            } else {dia = 1 ; mes = 4 ;
            
            }
            
            break;
            
        case 4:
            
            if (dia < 30) {dia++ ;
            
            } else {dia = 1 ; mes = 5 ;
            
            }
            
            break;

        case 5: 
            
            if (dia < 31) { dia++ ;
            
            } else { dia = 1 ; mes = 6 ;
            
            }
            
            break;

        case 6: 
            
            if (dia < 30) { dia++ ;
            
            } else {dia = 1 ; mes = 7 ;
            
            }
            
            break;

        case 7: 
            
            if (dia < 31) { dia++ ;
            
            } else { dia = 1 ; mes = 8 ;
            
            }
            
            break;
    
        case 8: 
            
            if (dia < 31) {dia++ ;
            
            } else {dia = 1 ; mes = 9 ;
            
            }
            
            break;
           
        case 9: 
            
            if (dia < 30) { dia++ ;
            
            } else { dia = 1 ; mes = 10 ;
            
            }
            
            break;

        case 10: 
            
            if (dia < 31) {dia++ ;
            
            } else { dia = 1 ; mes = 11 ;
            
            }
            
            break;
            
        case 11: 
            
            if (dia < 30) { dia++ ;
            
            } else { dia = 1 ; mes = 12 ;
            
            }
            
            break;
            
        case 12: // Diciembre
            if (dia < 31) { dia++ ;
            
            } else { dia = 1 ; mes = 1; año++ ;
            
            }
            
            break;
    }

    JOptionPane.showMessageDialog(null, "La fecha siguiente es: " + dia + "/" + mes + "/" + año);
}

}
