/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: panelesVentanaJDialog
* Archivo: PanelCabecera.java
* Autor/a: Diego Casado Martínez
* Fecha: 26 nov 2025 13:32:44
*
* Descripción:
* [Resumen del propósito del archivo/clase.]
*
* Licencia:
* [Condiciones de uso/licencia.]
*/

package panelesVentanaJDialog;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Panel de cabecera que muestra el título principal de la aplicación.
 *
 * Se utiliza en la parte superior del diálogo de altas.
 */
//Cabecera con título principal de la aplicación y estilo de fondo suave.
public class PanelCabecera extends JPanel {
	/**
     * Crea el panel de cabecera con un fondo suave, un borde titulado
     * y una etiqueta de título centrada.
     */
	public PanelCabecera() {
		//Color suave
		setBackground(new Color(200, 220, 255));
        setBorder(BorderFactory.createTitledBorder("Información"));
        
        JLabel lblTitulo = new JLabel("Gestión Apartamentos Turísticos Casado",SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        this.add(lblTitulo);
	}
}
