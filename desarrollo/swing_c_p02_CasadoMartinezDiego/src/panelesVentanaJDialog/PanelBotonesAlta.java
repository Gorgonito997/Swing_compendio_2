/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: panelesVentanaJDialog
* Archivo: PanelBotonesAlta.java
* Autor/a: Diego Casado Martínez
* Fecha: 26 nov 2025 13:38:44
*
/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: panelesVentanaJDialog
* Archivo: PanelBotonesAlta.java
* Autor/a: Diego Casado Martínez
* Fecha: 26 nov 2025 15:30:15
*
* Descripción:
* [Resumen del propósito del archivo/clase.]
*
* Licencia:
* [Condiciones de uso/licencia.]
*/

package panelesVentanaJDialog;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Panel que agrupa los botones de acción del formulario de altas.
 *
 * Incluye los botones de imprimir, nuevo y guardar, que son conectados
 * desde la {@link VentanaDialogo}.
 */
//Panel con los botones de acción de altas: Imprimir, Nuevo y Guardar.
public class PanelBotonesAlta extends JPanel {
	
	
	private JButton imprimirJButton;
	
	private JButton nuevoJButton;
	
	public JButton guardarJButton;
	// Configura el layout horizontal y crea los tres botones principales.
	 /**
     * Configura el layout horizontal y crea los botones de imprimir,
     * nuevo y guardar con su texto por defecto.
     */
	public PanelBotonesAlta() {
		
		setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
		
		
		imprimirJButton = new JButton("Imprimir a Documento");
		imprimirJButton.setToolTipText("Vuelca los datos al panel de Resumen");
		nuevoJButton = new JButton("Nuevo");
		nuevoJButton.setToolTipText("Limpia el formulario y lo deja en estado inicial");
		guardarJButton = new JButton("Guardar");
		guardarJButton.setToolTipText("Guarda el registro si los datos son correctos");
		
		add(imprimirJButton);
		add(nuevoJButton);
		add(guardarJButton);
	}
	
	
	public JButton getImprimirJButton() {
		return imprimirJButton;
	}

	public JButton getNuevoJButton() {
		return nuevoJButton;
	}

	public JButton getGuardarJButton() {
		return guardarJButton;
	}
	
}