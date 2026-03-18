/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallercito.pkg4;

import javax.swing.JOptionPane;

public class Tallercito4 {

   
    public static void main(String[] args) {
        
        ejercicio1();
        
    }
       public static void ejercicio1() {
       
        String nombres[] =  new String[50];
        int telefonos[] =  new int[50];
        
        int cantidad = 0 ; 
       
        while (true) {

            int menu = Integer.parseInt(JOptionPane.showInputDialog(" ------ MENU ------ \n"
                    + "1. Registrar estudiante. \n"
                    + "2. Consultar  estudiante. \n"
                    + "3. Modificar nombre estudiante.\n"
                    + "4. Modificar telefono estudiante. \n"
                    + "5. Eliminar estudiante.\n"
                    + "6. Imprimir  listado.\n"
                    + "7. Salir.\n "));

            switch (menu) {

                case 1:
                    if (cantidad <= 50) {
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del estudiante: ");
                    int telefono = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero telefono "));
                    nombres[cantidad] = nombre ;
                    telefonos[cantidad] = telefono ;
                    cantidad ++;
                    
                    JOptionPane.showMessageDialog(null, "¡Registro Realizado con exito!"); 
                        
                    } else {
                        
                       JOptionPane.showMessageDialog(null, "¡Registro invalildo!"); 
                    }

                    break;

                case 2:

                    break;

                case 3:

                    break;
                   
                case 4:

                    break;

                case 5:

                    break;

                case 6:

                    break;

                case 7:

                    System.exit(0);

            }
        }

    }
}


