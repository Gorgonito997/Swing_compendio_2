/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: swing_c_p02_CasadoMartinezDiego
* Archivo: main.java
* Autor/a: Diego Casado Martínez
* Fecha: 26 nov 2025 10:45:59
*
* Descripción:
* [Resumen del propósito del archivo/clase.]
*
* Licencia:
* [Condiciones de uso/licencia.]
*/

package swing_c_p02_CasadoMartinezDiego;

/**
 * Clase principal de arranque de la aplicación de gestión de apartamentos.
 * 
 * Se limita a lanzar la {@link VentanaPrincipal} en el hilo de eventos de Swing.
 */
public class main {
	 /**
     * Punto de entrada de la aplicación.
     *
     * @param args argumentos de línea de comandos (no se utilizan).
     */
	 public static void main(String[] args) {
	        javax.swing.SwingUtilities.invokeLater(() -> {
	            new VentanaPrincipal().setVisible(true);
	        });
	    }
}
