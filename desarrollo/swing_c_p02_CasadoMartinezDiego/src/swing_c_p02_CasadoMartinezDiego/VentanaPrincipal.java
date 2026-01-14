/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: swing_c_p02_CasadoMartinezDiego
* Archivo: VentanaPrincipal.java
* Autor/a: Diego Casado Martínez
* Fecha: 26 nov 2025 10:46:12
*
* Descripción:
* [Resumen del propósito del archivo/clase.]
*
* Licencia:
* [Condiciones de uso/licencia.]
*/

package swing_c_p02_CasadoMartinezDiego;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.UIManager;

/**
 * Ventana principal de la aplicación "Gestión Apartamentos Turísticos Casado".
 *
 * Configura el icono, el aspecto visual global (UIManager), la barra de menús
 * y el panel central con los botones de alta y baja de pisos.
 */
//Ventana principal de la aplicación (menú, barra de botones, aspecto general).
public class VentanaPrincipal extends JFrame{
	// Calculamos tamaño de pantalla para abrir la ventana a media resolución.
	  Toolkit tk = Toolkit.getDefaultToolkit();
	    Dimension d = tk.getScreenSize();

	    int ancho = d.width / 2;
	    int alto  = d.height / 2;
	    
	    MenuOpciones barraOpciones = new MenuOpciones(this);
	    
	    ImageIcon iconoAltaOriginal = new ImageIcon(getClass().getResource("/recursos/alta.png"));
        Image iconoEscaladoAlta = iconoAltaOriginal.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        
        ImageIcon iconoBajaOriginal = new ImageIcon(getClass().getResource("/recursos/baja.png"));
        Image iconoEscaladoBaja = iconoBajaOriginal.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ImageIcon iconoBajaIcon = new ImageIcon(iconoEscaladoBaja);
        ImageIcon iconoAltaIcon = new ImageIcon(iconoEscaladoAlta);
        
        JButton bajaButton = new JButton("Baja", iconoBajaIcon);
        
		JButton altaButton = new JButton("Alta", iconoAltaIcon);
		
		/**
	     * Crea la ventana principal, aplica el tamaño inicial, el icono
	     * y registra los componentes principales (barra de menús y panel de botones).
	     */	
		
	public VentanaPrincipal() {
		 super("Gestión Apartamentos Turisticos Casado");
		 

	        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        this.setSize(ancho,alto);
	        this.setLocationRelativeTo(null); 
	        this.setResizable(true);
	        ImageIcon iconoOriginal = new ImageIcon(getClass().getResource("/recursos/casa.png"));
	        Image iconoEscalado = iconoOriginal.getImage().getScaledInstance(32, 20, Image.SCALE_SMOOTH);
	        setIconImage(iconoEscalado);
	        
	        ImageIcon iconoAltaOriginal = new ImageIcon(getClass().getResource("/recursos/alta.png"));
	        Image iconoEscaladoAlta = iconoAltaOriginal.getImage().getScaledInstance(32, 20, Image.SCALE_SMOOTH);
	        
	        ImageIcon iconoBajaOriginal = new ImageIcon(getClass().getResource("/recursos/baja.png"));
	        Image iconoEscaladoBaja = iconoBajaOriginal.getImage().getScaledInstance(32, 20, Image.SCALE_SMOOTH);
	     // Personalizamos la paleta de colores por defecto de la interfaz.
	        UIManager.put("Panel.background", Color.decode("#F5F5F5"));
	        UIManager.put("Label.foreground", Color.decode("#212121"));
	        UIManager.put("Button.background", Color.decode("#1565C0"));
	        UIManager.put("Button.foreground", Color.WHITE);
	        UIManager.put("TitledBorder.titleColor", Color.decode("#1565C0"));
	        
	        
	        
	        this.setJMenuBar(barraOpciones.crearBarraOpciones());
	        altaButton.addActionListener(e -> new VentanaDialogo(null));
	        
	        getContentPane().setLayout(new BorderLayout());
	        
	        this.add(crearPanelBotones(),BorderLayout.CENTER);
	        


	        this.setVisible(true);
	}
	/**
     * Construye el panel central con los botones de "Alta" y "Baja".
     *
     * @return panel ya configurado listo para ser añadido al contenedor principal.
     */
	// Añadimos al centro el panel con los botones de Alta/Baja.
	public JPanel crearPanelBotones() {
		JPanel panelCentro = new JPanel(new java.awt.GridBagLayout());
		JPanel flBotonesJPanel = new JPanel();
		flBotonesJPanel.setLayout(new FlowLayout());
		bajaButton.setFont(new Font("Segoe UI",Font.BOLD,16));
		altaButton.setFont(new Font("Segoe UI",Font.BOLD,16));
		
		ActionListener mensajeBajActionListener = e -> barraOpciones.mostrarDialogoBajaPisos();
		bajaButton.addActionListener(mensajeBajActionListener);
		
		
		this.getRootPane().setDefaultButton(altaButton);
		altaButton.setMnemonic('A');
		bajaButton.setMnemonic('B');
		flBotonesJPanel.add(altaButton);
		flBotonesJPanel.add(bajaButton);
		
		panelCentro.add(flBotonesJPanel);
		return panelCentro;
		
	}
	
	public void abrirAltas() {
		
		
	}

}
