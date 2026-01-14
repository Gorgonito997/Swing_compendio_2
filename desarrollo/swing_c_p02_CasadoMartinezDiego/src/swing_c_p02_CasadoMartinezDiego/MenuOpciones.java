/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: swing_c_p02_CasadoMartinezDiego
* Archivo: MenuOpciones.java
* Autor/a: Diego Casado Martínez
* Fecha: 26 nov 2025 10:54:56
*
* Descripción:
* [Resumen del propósito del archivo/clase.]
*
* Licencia:
* [Condiciones de uso/licencia.]
*/

package swing_c_p02_CasadoMartinezDiego;

import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;
/**
 * Encapsula la creación y configuración de la barra de menús de la aplicación.
 *
 * Ofrece opciones de archivo, registro y ayuda, y delega las acciones
 * en la {@link VentanaPrincipal} asociada.
 */
public class MenuOpciones {
	private VentanaPrincipal ventana;
	public MenuOpciones(VentanaPrincipal ventana) {
		this.ventana = ventana;
	}
	// Crea y configura la barra de menús principal de la aplicación.
	public JMenuBar crearBarraOpciones() {
		JMenuBar barraOpcionesBar = new JMenuBar();
		JMenu menuArchivoJMenu = new JMenu("Archivo");
		JMenuItem itemSalirItem = new JMenuItem("Salir");
		JMenu menuRegistroJMenu = new JMenu("Registro");
		JMenu menuAyudaJMenu = new JMenu("Ayuda");
		JMenuItem itemAltaPisosItem = new JMenuItem("Alta Pisos");
		JMenuItem itemBajaPisosItem = new JMenuItem("Baja Pisos");
		JMenuItem itemAcercaDeItem = new JMenuItem("Acerca De...");
		
		menuArchivoJMenu.setMnemonic('A');
		itemSalirItem.setMnemonic('S');
		menuAyudaJMenu.setMnemonic('H');
		menuRegistroJMenu.setMnemonic('R');
		itemAltaPisosItem.setMnemonic('A');
		itemAcercaDeItem.setMnemonic('D');
		itemAltaPisosItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N,InputEvent.CTRL_DOWN_MASK));
		itemBajaPisosItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B,InputEvent.CTRL_DOWN_MASK));
		itemSalirItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q,InputEvent.CTRL_DOWN_MASK));
		itemAcercaDeItem.setMnemonic('U');
		
		barraOpcionesBar.add(menuArchivoJMenu);
		barraOpcionesBar.add(menuRegistroJMenu);
		barraOpcionesBar.add(menuAyudaJMenu);
		menuArchivoJMenu.add(itemSalirItem);
		menuRegistroJMenu.add(itemAltaPisosItem);
		menuRegistroJMenu.add(itemBajaPisosItem);
		menuAyudaJMenu.add(itemAcercaDeItem);
		
		// Listeners para distintas acciones de los botones
		ActionListener dialogoBajaActionListener = e -> mostrarDialogoBajaPisos();
		ActionListener dialogoAcercaDeActionListener = e -> mostrarDialogoAcercaDe();
		ActionListener cerrarVentanActionListener = e -> ventana.dispose();
		itemSalirItem.addActionListener(cerrarVentanActionListener);
		itemBajaPisosItem.addActionListener(dialogoBajaActionListener);
		itemAcercaDeItem.addActionListener(dialogoAcercaDeActionListener);
		return barraOpcionesBar;
		
	}
	/**
     * Construye la barra de menús completa de la aplicación.
     *
     * @return {@link JMenuBar} listo para ser instalado en la ventana principal.
     */
	public void mostrarDialogoBajaPisos() {
		 JOptionPane.showMessageDialog(
                 ventana,
                 "Función no implementada.",
                 "Aviso",
                 JOptionPane.INFORMATION_MESSAGE
         );
	}
	/**
     * Muestra un cuadro de diálogo informativo con los datos del autor
     * y el nombre de la aplicación.
     */
	public void mostrarDialogoAcercaDe() {
		 JOptionPane.showMessageDialog(
                 ventana,
                 """
                 Gestión de Apartamentos Turísticos Casado
                 Autor: Diego Casado Martínez
                 IES Al-Ándalus - Desarrollo Interfaces
                 """,
                 "Acerca de",
                 JOptionPane.INFORMATION_MESSAGE
         );
	}
}
