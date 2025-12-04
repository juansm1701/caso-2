
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso2;

import javax.swing.JOptionPane;

/**
 *
 * @author jdsan
 */
public class avion {

    private String clase;
    private String[][] asientos;
    private double precios;
    private double codAsiento;

    public avion(String clase, int filas, int columnas, double precios, double codAsiento) {
        this.clase = clase;
        this.asientos = new String[filas][columnas];
        this.precios = precios;
        this.codAsiento = codAsiento;
        
        
        
    }


    // Mostrar todos los asientos y vuelos
    public void mostrarAsientos() {
        StringBuilder cl = new StringBuilder("Clase actual: " + clase + "\n\n" + "Precios: " + precios + "Codigo de asiento: " + codAsiento );
        char filaLetra = 'A';
        for (int i = 0; i < asientos.length; i++) {
            cl.append(filaLetra).append(" ");
            for (int j = 0; j < asientos[i].length; j++) {
                if (asientos[i][j] == null) {
                    cl.append("[ ] "); // asiento libre
                } else {
                    cl.append("[X] "); // asiento ocupado
                }
            }
            cl.append("\n");
            filaLetra++;
        }
        JOptionPane.showMessageDialog(null, cl.toString());
    }
    // Modificar clase
        String nuevaClase;
        double nuevoPrecio;
    public void cambiarClase() {
        
        this.precios = nuevoPrecio;
        this.clase = nuevaClase;
        int selec;
        do {
            selec = Integer.parseInt(JOptionPane.showInputDialog(
                "Menú clase avion\n" +
                "1. Clase Primera Precio: $120\n" +
                "2. Clase Business Precio: $180\n" +
                "3. Clase Economica Precio: $100\n" +
                "4. Salir\n" +
                "Seleccione una opción:"));

            switch (selec) {
                case 1:
                    nuevaClase = "Primera";
                    nuevoPrecio = 120;
                    break;
                    
                    case 2:
                    nuevaClase = "Business";
                    nuevoPrecio = 180;
                    break;
                    
                    case 3:
                    nuevaClase = "Economica";
                    nuevoPrecio = 100;
                    break;
                    
                    case 4:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } while (selec != 4);
        this.clase = nuevaClase;
        JOptionPane.showMessageDialog(null, "Clase cambiada a: " + nuevaClase);
    }
        
    // Asignar codigo de asiento
    public void asignarCodigo(double nuevoCodigo){
    this.codAsiento = nuevoCodigo;
    double min = 109324;
    double max = 1838494003;
    nuevoCodigo  = (double) (Math.random() * ((max - min) + 1)) + min; 
    }
    // Asignar asiento (uno a uno)
    public void asignarAsiento(int fila, int columna, String nombre, String nacionalidad, double pasaporte) {
        if (asientos[fila][columna] == null) {
            asientos[fila][columna] = nombre;
            JOptionPane.showMessageDialog(null, "Asiento asignado a " + nombre);
        } else {
            JOptionPane.showMessageDialog(null, "Ese asiento ya está ocupado.");
        }

    }
}


