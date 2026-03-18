/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallercitoo.pkg4;

import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class Tallercitoo4 {

    public static void main(String[] args) {
        
        ejercicio2();
    }
     public static void ejercicio1() {
       
        String nombres[] =  new String[50];
        String telefonos[] =  new String[50];
        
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
                    if (cantidad < 50) {
                        
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del estudiante: ");
                    
                    String telefono = JOptionPane.showInputDialog("Ingrese el numero telefono ");
                    
                    // Use String para telefono ya que si usaba Int no me dejaba más de 5 y en float me salia con decimal //
                    
                    nombres[cantidad] = nombre ;
                    
                    telefonos[cantidad] = telefono ;
                    
                    cantidad ++;
                    
                    JOptionPane.showMessageDialog(null, "¡Registro Realizado con exito!"); 
                        
                    } else {
                        
                       JOptionPane.showMessageDialog(null, "¡Registro invalido!"); 
                    }

                    break;

                case 2:
                    
                    String buscar = JOptionPane.showInputDialog("Ingrese el nombre que desea consultar: ") ; 
                    boolean encontrado = false ; 
                    
                    
                    for (int i = 0; i < cantidad; i++) {
                        
                        if (nombres[i].equalsIgnoreCase(buscar)) {
                            
                            JOptionPane.showMessageDialog(null, "Estudiante encontrado: "
                                    + " \nNombre:" + nombres[i]
                                    + " \nTelefono: "  + telefonos[i]);
                            encontrado = true ;
                            break;
                            
                        }
                    }
                        
                        if (!encontrado) {
                            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
                        }
                        break; 
                        
                case 3:
                
                    String buscarnombre = JOptionPane.showInputDialog("Escriba el nombre del estudiante que quiere modificar: ") ;
                    
                    boolean encontradonombre = false ;
                    
                    for (int i = 0; i < cantidad; i++) {

                        if (nombres[i].equalsIgnoreCase(buscarnombre)) {

                            String nuevonombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre: ");
                            nombres[i] = nuevonombre;

                            JOptionPane.showMessageDialog(null, "Nombre modificado correctamente");
                            encontradonombre = true;
                            break;
                            
                        }
                    }
                        
                        if (!encontradonombre) {
                            
                            JOptionPane.showMessageDialog(null,"NOMBRE NO MODIFICADO");
                        }
                        
                        break;
                        
                case 4:
                    
                    String telefonoss = JOptionPane.showInputDialog("Escriba el telefono del estudiante que quiere modificar: ") ;
                    boolean encontradoTel = false;
                    
                    for (int i = 0; i < cantidad; i++) {

                        if (nombres[i].equalsIgnoreCase(telefonoss)) {

                            String nuevotelefono = JOptionPane.showInputDialog("Ingrese el nuevo numero de telefono: ") ;
                            
                            telefonos[i] = nuevotelefono ;
                            
                            JOptionPane.showMessageDialog(null, "¡Cambio exitoso!");
                            encontradoTel = true ;
                            break;
                            
                        }
                        
                    }
                        
                        if (!encontradoTel) {
                            
                            JOptionPane.showMessageDialog(null, "¡PROCESO INCORRECTO!!");
                        }
                    
                    break;

                case 5:
                    
                    String eliminar = JOptionPane.showInputDialog("Ingrese el nombre del estudiante que desea eliminar: ") ;
                    boolean encontradoeliminar = false; 
                    
                    for (int i = 0; i < cantidad; i++) {
                        
                        if (nombres[i].equalsIgnoreCase(eliminar)) {
                            
                            for (int j = i; j < cantidad; j++) {
                                
                                nombres[j] = nombres[j+1];
                                telefonos[j] = telefonos[j+1] ;
                                
                            }
                            cantidad -- ;
                            JOptionPane.showMessageDialog(null, "¡ELIMINACION CORRECTA!!");
                            encontradoeliminar = true ;
                            break; 
                        }
                        
                    }
                    if (!encontradoeliminar) {
                        
                        JOptionPane.showMessageDialog(null, "NO SE PUDO ELIMINAR");
                    }

                    break;

                case 6:
                    
                    if (cantidad == 0) {
                        
                        JOptionPane.showMessageDialog(null, "NO HAY ESTUDIANTES");
                        
                    } else {
                        
                        String lista = "Listado de estudiantes:\n ";
                        
                        for (int i = 0; i < cantidad; i++) {
                            
                            lista += ("Nombre: " + nombres[i] + "  Telefonp: " + telefonos[i] + "\n") ; 
                            
                        }
                        
                        JOptionPane.showMessageDialog(null,lista) ;
                }

                    break;

                case 7:

                    System.exit(0);

            }
        }

    }
     
     public static void ejercicio2() {
         
         String cedulas[] = new String[50];
        int compradas[] = new int[50];

        int cantidadpersonas = 0;
        int totalboletas = 50;

        while (true) {

            if (totalboletas == 0) {
                JOptionPane.showMessageDialog(null, "BOLETAS AGOTADAS");
                System.exit(0);
            }

            String cedula = JOptionPane.showInputDialog("Ingrese el número de su cédula:");

            boolean encontrada = false;

            for (int i = 0; i < cantidadpersonas; i++) {

                if (cedulas[i].equals(cedula)) {

                    encontrada = true;

                    if (compradas[i] == 4) {

                        JOptionPane.showMessageDialog(null,"Ya alcanzó el límite de 4 boletas.\n Venta rechazada.");
                        
                    } else {

                        int disponiblespersona = 4 - compradas[i];

                        int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Puede comprar hasta " + disponiblespersona + " boletas.\n¿Cuántas desea comprar?"));

                        if (cantidad <= disponiblespersona && cantidad <= totalboletas) {

                            compradas[i] += cantidad;
                            totalboletas -= cantidad;

                            JOptionPane.showMessageDialog(null,"Compra exitosa.\n"
                                    + "Total vendidas: " + (50 - totalboletas)
                                    + "\nDisponibles: " + totalboletas);
                        } else {

                            JOptionPane.showMessageDialog(null,
                                    "Cantidad inválida o supera el límite.");
                        }
                    }

                    break;
                }
            }
            
            if (!encontrada) {

                int cantidad = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                "No está registrado.\nPuede comprar hasta 4 boletas.\n¿Cuántas desea comprar?"));

                if (cantidad <= 4 && cantidad <= totalboletas) {

                    cedulas[cantidadpersonas] = cedula;
                    compradas[cantidadpersonas] = cantidad;
                    cantidadpersonas++;

                    totalboletas -= cantidad;

                    JOptionPane.showMessageDialog(null, "Compra exitosa.\n"
                            + "Total vendidas: " + (50 - totalboletas)
                            + "\nDisponibles: " + totalboletas);

                } else {

                    JOptionPane.showMessageDialog(null,"Cantidad inválida o supera el límite.");
                }
            }
        }
    }
}
    
