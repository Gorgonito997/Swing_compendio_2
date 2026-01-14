package swing_c_p02_CasadoMartinezDiego;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import panelesVentanaJDialog.PanelBotonesAlta;
import panelesVentanaJDialog.PanelCabecera;
import panelesVentanaJDialog.PanelDatosArrendador;
import panelesVentanaJDialog.PanelDatosInmueble;
import panelesVentanaJDialog.PanelResumen;
//Diálogo modal para dar de alta los datos del arrendador y del inmueble.

/**
 * Diálogo modal de altas de pisos.
 *
 * Agrupa en una única ventana:
 * <ul>
 *   <li>Los datos del arrendador.</li>
 *   <li>Los datos del inmueble.</li>
 *   <li>Un panel de resumen con pestañas.</li>
 *   <li>Un panel de botones para imprimir, crear nuevo y guardar.</li>
 * </ul>
 */
public class VentanaDialogo extends JDialog {
	
	// Paneles que componen el contenido del diálogo.
	private PanelCabecera panelCabecera;
	
	private PanelDatosArrendador panelDatosArrendador;
	
	private PanelDatosInmueble panelDatosInmueble;
	
	private PanelResumen panelResumen;
	
	private PanelBotonesAlta panelBotonesAlta;
	 /**
     * Construye el diálogo modal de altas, inicializando su diseño mediante
     * un {@link GridBagLayout} y añadiendo los paneles de datos y resumen.
     *
     * @param owner ventana propietaria sobre la que se centra el diálogo.
     */

	public VentanaDialogo(JFrame owner) {
		
		super(owner, "Alta Pisos", true); 
		
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Dimension screen = toolkit.getScreenSize();
		Insets insets = toolkit.getScreenInsets(getGraphicsConfiguration());

		
		int ancho = screen.width - insets.left - insets.right;
		int alto  = screen.height - insets.top - insets.bottom;
		// Configuración básica del JDialog .
		this.setSize(ancho, alto);
		this.setLocation(insets.left, insets.top);
		this.setLocationRelativeTo(null); 
		
		ImageIcon iconoOriginal = new ImageIcon(getClass().getResource("/recursos/casa.png"));
		Image img = iconoOriginal.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
		this.setIconImage(img);
		
		this.getContentPane().setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		//Configuramo las constraint del layout
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.fill = GridBagConstraints.BOTH;
		
		
		panelCabecera        = new PanelCabecera();
		panelDatosArrendador = new PanelDatosArrendador();
		panelDatosInmueble   = new PanelDatosInmueble();
		panelResumen         = new PanelResumen();
		panelBotonesAlta     = new PanelBotonesAlta();
		
		
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		gbc.weightx = 1.0;
		gbc.weighty = 0.0;
		getContentPane().add(panelCabecera, gbc);
		
		
		gbc.gridwidth = 1;
		gbc.gridheight = 1;
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0.5;
		gbc.weighty = 0.5;     
		getContentPane().add(panelDatosArrendador, gbc);
		
		
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.gridwidth = 1;
		gbc.gridheight = 2;        
		gbc.weightx = 0.5;
		gbc.weighty = 1.0;         
		
		getContentPane().add(panelDatosInmueble, gbc);
		
		
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.gridwidth = 1;
		gbc.gridheight = 1;        
		gbc.weightx = 0.5;
		gbc.weighty = 0.5; 
		getContentPane().add(panelResumen, gbc);
		
		
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.gridwidth = 2;
		gbc.gridheight = 1;        
		gbc.weightx = 1.0;
		gbc.weighty = 0.0;
		getContentPane().add(panelBotonesAlta, gbc);
		
		
		getRootPane().setDefaultButton(panelBotonesAlta.getGuardarJButton());
		
		panelBotonesAlta.getImprimirJButton().addActionListener(e -> imprimirResumen());

	    
	    panelBotonesAlta.getNuevoJButton().addActionListener(e -> nuevoRegistro());

	    
	    panelBotonesAlta.getGuardarJButton().addActionListener(e -> guardarRegistro());
		
		this.setVisible(true);
	}
	//Método para imprimir los datos en el textArea del tabbed pane
	 /**
     * Valida todos los datos y, si no hay errores, genera el resumen
     * en texto del arrendador y del inmueble en el {@link PanelResumen}.
     */
	private void imprimirResumen() {
		if (!validarTodo()) return;
	    String resumenArrendador = panelDatosArrendador.obtenerResumen();
	    String resumenInmueble   = panelDatosInmueble.obtenerResumen();

	    panelResumen.setTextoArrendador(resumenArrendador);
	    panelResumen.setTextoInmueble(resumenInmueble);
	}
	/**
     * Limpia los datos introducidos en los paneles de arrendador e inmueble
     * y deja la interfaz lista para introducir un nuevo registro.
     */
	//Limpia todos los campos de los paneles a traves del metodo reset d ecada uno
	private void nuevoRegistro() {
		panelDatosArrendador.reset();
	    panelDatosInmueble.reset();
	    panelResumen.reset(); 
	}
	 /**
     * Valida todos los datos y, si son correctos, simula el guardado del registro,
     * mostrando un mensaje de confirmación al usuario.
     */
	
	private void guardarRegistro() {
		panelDatosInmueble.bloqueaPerderFoco(true);
		if (!validarTodo()) return;
	    
	    JOptionPane.showMessageDialog(
	            this,
	            "Registro guardado correctamente.",
	            "Guardar",
	            JOptionPane.INFORMATION_MESSAGE
	    );
	    panelDatosInmueble.bloqueaPerderFoco(false);
	}
	 /**
     * Ejecuta la validación conjunta de los datos del arrendador y del inmueble.
     *
     * @return {@code true} si no se ha detectado ningún error; {@code false} en caso contrario.
     */
	// Valida los datos de ambos paneles y construye un mensaje de error común.
	private boolean validarTodo() {
	    StringBuilder errores = new StringBuilder();
	    if (!panelDatosArrendador.esValido()) {
	        errores.append("DATOS DEL ARRENDADOR:\n");
	        errores.append(panelDatosArrendador.getErrores());
	        errores.append("\n");
	    }
	    if (!panelDatosInmueble.esValido()) {
	        errores.append("DATOS DEL INMUEBLE:\n");
	        errores.append(panelDatosInmueble.getErrores());
	        errores.append("\n");
	    }
	    if (errores.length() > 0) {
	        JOptionPane.showMessageDialog(
	                this,
	                errores.toString(),
	                "Datos incompletos",
	                JOptionPane.ERROR_MESSAGE
	        );
	        return false;
	    }

	    return true;
	}

	
	
	public PanelDatosArrendador getPanelDatosArrendador() {
		return panelDatosArrendador;
	}

	public PanelDatosInmueble getPanelDatosInmueble() {
		return panelDatosInmueble;
	}
	
	public PanelResumen getPanelResumen() {
		return panelResumen;
	}
	
	public PanelBotonesAlta getPanelBotonesAlta() {
		return panelBotonesAlta;
	}
}
