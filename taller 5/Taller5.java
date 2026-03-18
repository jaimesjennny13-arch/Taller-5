/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller.pkg5;

import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class Taller5 {

   
    public static void main(String[] args) {
        
          while (true) {     
              
            int menu= Integer.parseInt(JOptionPane.showInputDialog(" MENU\n"+"1. CALIFICACIONES\n"
                    +"2. SALIR"));
            
            switch (menu) {
                
                case 1:
                    calificaciones();
                    break;
                    
                case 2:
                    System.exit(0);
                    break;
            }
            
        }
    }
    public static void calificaciones() {
        
        int n1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de estudiantes que va a evaluar"));
        int por = Integer.parseInt(JOptionPane.showInputDialog("seleccione el ponderado: \n"+"1. Proyecto (30%), Parcial (30%), Final (40)\n"+"2. Proyecto (40%), Parcial (40%), Final (20%)"));
        int con = 0;
        int conr=0;
        
        for (int i = 1; i <= n1; i++) {
            
            JOptionPane.showMessageDialog(null, "Ingresar datos del Estudiante " + i);
            
            float nProyecto = Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota del proyecto: "));
            float nParcial = Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota del parcial: "));
            float nFinal = Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota final: "));
            float nac = 0;
            
            switch (por) {
                
                case 1:
                    double notafinala = (nProyecto*0.30 )+(nParcial*0.30)+(nFinal*0.40);
                    if (notafinala>=3.0){
                        JOptionPane.showMessageDialog(null, "su nota final es: "+notafinala);
                        JOptionPane.showMessageDialog(null,"APROBADO");
                        con++;
                        
                    }else {
                        JOptionPane.showMessageDialog(null, "su nota filan es: "+notafinala);
                        JOptionPane.showMessageDialog(null, "REPROBADO");
                        conr++;
                    }
                    
                    break;
                    
                case 2:
                    double notafinala1 = (nProyecto * 0.40) + (nParcial * 0.40) + (nFinal * 0.20);
                    if (notafinala1>=3.0){
                        JOptionPane.showMessageDialog(null, "su nota final es: "+notafinala1);
                        JOptionPane.showMessageDialog(null,"APROBADO");
                        con++;
                    }else{
                        JOptionPane.showMessageDialog(null, "su nota final es: "+notafinala1);
                        JOptionPane.showMessageDialog(null, "REPROBADO");
                        conr++;
                    }
                    break;
                    
            }
            
            }
        
        JOptionPane.showMessageDialog(null, "RESUMEN DEL GRUPO:\n" +
                "Total estudiantes: " + n1+ "\n" +
                "Total aprobados: " + con+"\n"+
                "Total reprobados: "+conr);
        
            
            
        }
    }
    

