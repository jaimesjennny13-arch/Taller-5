/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller3;

import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class TALLER3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    public static void ejercicio1() {

        while (true) {

            int menu = Integer.parseInt(JOptionPane.showInputDialog("Escriba 1 para saludar, 2 para despedirse o 3 para salir: "));
            
            switch (menu) {
                case 1:

                    JOptionPane.showMessageDialog(null, "¡HOLA, HUMANO! ");

                    break;

                case 2:

                    JOptionPane.showMessageDialog(null, "¡BYE BYE, HUMANO! ");

                    break;

                case 3:

                    System.exit(0);

            }

        }
    }

    public static void ejercicio2() {

        while (true) {

            int menu1 = Integer.parseInt(JOptionPane.showInputDialog("   MENU   \n"
                    + "Ingrese 1 Calcular área del cuadrado.\n"
                    + "2 Calcular área del  círculo.\n "
                    + "3 Calcular área del  triángulo.\n "
                    + "4 Calcular área del rectángulo.\n "
                    + "5 Salir:\n "));

            switch (menu1) {
                case 1:

                    float n1 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el valor del lado del cuadrado: "));

                    JOptionPane.showMessageDialog(null, "El valor del area del cuadrado es: " + (n1 * n1));

                    break;

                case 2:

                    float n2 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el radio del circulo: "));

                    JOptionPane.showMessageDialog(null, "El valor del area del circulo es: " + (Math.PI * n2 * n2));

                case 3:

                    float n3 = Float.parseFloat(JOptionPane.showInputDialog("ingrese el valor de la base del triangulo: "));
                    float n4 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el valor de la altura del triangulo: "));

                    JOptionPane.showMessageDialog(null, "El valor del area del traingulo es: " + (n3 * n4) / 2);

                case 4:

                    float n5 = Float.parseFloat(JOptionPane.showInputDialog("ingrese el valor de la base del rectangulo: "));
                    float n6 = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el valor de la altura del rectangulo: "));

                    JOptionPane.showMessageDialog(null, "El valor del area del rectangulo es: " + (n5 * n6));

                case 5:

                    System.exit(0);
            }
        }

    }

    public static void ejercicio3() {

    String nombres[] = new String[50];
    float matnotas[] = new float[50];
    float ingnotas[] = new float[50];
    float espnotas[] = new float[50];

    int cantidad = 0;

    while (true) {

        int menu3 = Integer.parseInt(JOptionPane.showInputDialog(
                "   MENU:\n"
                + "1. Registrar notas.\n"
                + "2. Calcular promedio por materia.\n"
                + "3. Calcular promedio total del curso.\n"
                + "4. Mostrar estudiantes aprobados y reprobados.\n"
                + "5. SALIR.\n"));

        switch (menu3) {

            case 1:

                String nombre = JOptionPane.showInputDialog("Nombre del estudiante:");
                nombres[cantidad] = nombre;

                float matnota = Float.parseFloat(JOptionPane.showInputDialog("Nota Matemáticas:"));
                matnotas[cantidad] = matnota;

                float ingnota = Float.parseFloat(JOptionPane.showInputDialog("Nota Inglés:"));
                ingnotas[cantidad] = ingnota;

                float espnota = Float.parseFloat(JOptionPane.showInputDialog("Nota Español:"));
                espnotas[cantidad] = espnota;

                cantidad++;
                break;

            case 2:

                float sumaMat = 0, sumaIng = 0, sumaEsp = 0;

                for (int i = 0; i < cantidad; i++) {
                    sumaMat += matnotas[i];
                    sumaIng += ingnotas[i];
                    sumaEsp += espnotas[i];
                }

                JOptionPane.showMessageDialog(null,
                        "Promedio Matemáticas: " + (sumaMat / cantidad) +
                        "\nPromedio Inglés: " + (sumaIng / cantidad) +
                        "\nPromedio Español: " + (sumaEsp / cantidad));
                break;

            case 3:

                float sumaTotal = 0;

                for (int i = 0; i < cantidad; i++) {
                    float promedioEst = (matnotas[i] + ingnotas[i] + espnotas[i]) / 3;
                    sumaTotal += promedioEst;
                }

                JOptionPane.showMessageDialog(null,
                        "Promedio total del curso: " + (sumaTotal / cantidad));
                break;

            case 4:

                String aprobados = "";
                String reprobados = "";

                for (int i = 0; i < cantidad; i++) {

                    float promedio = (matnotas[i] + ingnotas[i] + espnotas[i]) / 3;

                    while (promedio >= 3.0) {
                        aprobados += nombres[i] + " Promedio: " + promedio ;
                        break;
                    }

                    while (promedio < 3.0) {
                        reprobados += nombres[i] + " Promedio: " + promedio ;
                        break;
                    }
                }

                JOptionPane.showMessageDialog(null,
                        "APROBADOS:\n" + aprobados
                        + "\nREPROBADOS:\n" + reprobados);

                break;

            case 5:

            System.exit(0);
            
        }
    }
}
}
