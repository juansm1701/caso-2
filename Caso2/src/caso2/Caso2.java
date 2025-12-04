/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caso2;

import javax.swing.JOptionPane;

/**
 *
 * @author jdsan
 */
public class Caso2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear vuelo inicial y sala de 5 filas x 5 columnas
        avion Avion = new avion("Primera", 5, 5, 3211, 12345);

        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "Menú Avion\n" +
                "1. Mostrar asientos, clase, precios y codigo de asiento\n" +
                "2. Cambiar clase\n" +
                "3. Asignar asiento\n" +
                "4. Salir\n" +
                "Seleccione una opción:"));

            switch (opcion) {
                case 1:
                    Avion.mostrarAsientos();
                    break;
                case 2:
                    
                    Avion.cambiarClase();
                    break;
                case 3:
                    String filaStr = JOptionPane.showInputDialog("Ingrese la fila (A-E):");
                    int fila = filaStr.toUpperCase().charAt(0) - 'A'; // convertir letra a índice
                    int columna = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la columna (1-5):")) - 1;
                    double pasaporte = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el pasaporte:"));
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del Cliente:");
                    String nacionalidad = JOptionPane.showInputDialog("Ingrese su nacionalidad");
                    Avion.asignarAsiento(fila, columna, nombre, nacionalidad, pasaporte);
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } while (opcion != 4);
    }
    
}
