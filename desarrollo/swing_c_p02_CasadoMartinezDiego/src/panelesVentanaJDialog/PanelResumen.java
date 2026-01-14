/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: panelesVentanaJDialog
* Archivo: PanelResumen.java
* Autor/a: Diego Casado Martínez
*
* Descripción:
* Panel 4 - Resumen. Contiene un JTabbedPane con dos pestañas:
*  - "Arrendador": muestra los datos del arrendador formateados.
*  - "Inmueble": muestra los datos del inmueble formateados.
*/

package panelesVentanaJDialog;

import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
/**
 * Panel de resumen con un {@link JTabbedPane} y dos pestañas:
 * <ul>
 *   <li>"Arrendador": muestra el resumen de los datos personales.</li>
 *   <li>"Inmueble": muestra el resumen de los datos del inmueble.</li>
 * </ul>
 *
 * Ofrece métodos para actualizar y limpiar el contenido de ambas pestañas.
 */

public class PanelResumen extends JPanel {
	
	private JTabbedPane resumenTabbedPane;
	private JTextArea arrendadorTextArea;
	private JTextArea inmuebleTextArea;
	// Crea el JTabbedPane y las pestañas de resumen de arrendador e inmueble.
	public PanelResumen() {
		
		
		setBorder(BorderFactory.createTitledBorder("Resumen de la operación"));
		setLayout(new BorderLayout());
		resumenTabbedPane = new JTabbedPane();
		arrendadorTextArea = new JTextArea();
		arrendadorTextArea.setEditable(false); 
		arrendadorTextArea.setLineWrap(true);
		arrendadorTextArea.setWrapStyleWord(true);
		
		JScrollPane scrollArrendador = new JScrollPane(arrendadorTextArea);
		resumenTabbedPane.addTab("Arrendador", scrollArrendador);
		
		
		inmuebleTextArea = new JTextArea();
		inmuebleTextArea.setEditable(false);
		inmuebleTextArea.setLineWrap(true);
		inmuebleTextArea.setWrapStyleWord(true);
		
		JScrollPane scrollInmueble = new JScrollPane(inmuebleTextArea);
		resumenTabbedPane.addTab("Inmueble", scrollInmueble);
		add(resumenTabbedPane, BorderLayout.CENTER);
	}
	
	public void reset() {
	    setTextoArrendador("");
	    setTextoInmueble("");
	}

	
	
	
	// Actualiza el texto de la pestaña "Arrendador" y posiciona el cursor al inicio.
	public void setTextoArrendador(String texto) {
		arrendadorTextArea.setText(texto);
		arrendadorTextArea.setCaretPosition(0); 
	}
	
	// Actualiza el texto de la pestaña "Inmueble" y posiciona el cursor al inicio.
	public void setTextoInmueble(String texto) {
		inmuebleTextArea.setText(texto);
		inmuebleTextArea.setCaretPosition(0);
	}
	// Limpia el contenido de ambas pestañas del resumen.
	
	public void limpiarResumen() {
		arrendadorTextArea.setText("");
		inmuebleTextArea.setText("");
	}
}
