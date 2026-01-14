/*
* Proyecto: swing_c_p02_CasadoMartinezDiego
* Paquete: panelesVentanaJDialog
* Archivo: PanelDatosArrendador.java
* Autor/a: Diego Casado Martínez
* Fecha: 26 nov 2025 13:38:26
*
* Descripción:
* [Resumen del propósito del archivo/clase.]
*
* Licencia:
* [Condiciones de uso/licencia.]
*/

package panelesVentanaJDialog;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeListener;
import javax.swing.text.MaskFormatter;

/**
 * Panel de formulario con los datos personales del arrendador.
 *
 * Recoge nombre, apellidos, DNI, teléfono y edad (mediante un {@link JSlider}),
 * y proporciona métodos de validación y generación de un resumen textual.
 */
//Panel con los datos personales del arrendador.
public class PanelDatosArrendador extends JPanel {
	// Campos de texto y formateados del arrendador.
	private JTextField nombreJTextField;
    private JTextField apellidosJTextField;
    private JFormattedTextField dniJFormattedTextField;
    private JFormattedTextField telefonoJFormattedTextField;
 // Control deslizante para la edad y etiqueta asociada.
    private JSlider edadSlider;
    private JLabel edadValorLabel;
    
    
    public PanelDatosArrendador() {
    	setBorder(BorderFactory.createTitledBorder("Datos del Arrendador"));
    	 setLayout(new GridBagLayout());
    	 
    	 GridBagConstraints gbc = new GridBagConstraints();
         gbc.insets = new Insets(10, 10, 10, 10);
         gbc.anchor = GridBagConstraints.WEST;
        
         
         gbc.gridx = 0;
         gbc.gridy = 0;

         JLabel nombreJLabel = new JLabel("Nombre (&N):", SwingConstants.RIGHT);
         nombreJLabel.setDisplayedMnemonic('N');
         nombreJTextField = new JTextField(20);
         nombreJLabel.setLabelFor(nombreJTextField);
         
         JLabel apellidosJLabel = new JLabel("Apellidos (&A):", SwingConstants.RIGHT);
         apellidosJLabel.setDisplayedMnemonic('A');
         apellidosJTextField = new JTextField(20);
         apellidosJLabel.setLabelFor(apellidosJTextField);
         
         JLabel dniJLabel =new JLabel("DNI (&K):", SwingConstants.RIGHT);
         dniJLabel.setDisplayedMnemonic('K');
         dniJLabel.setLabelFor(dniJFormattedTextField);
         
         JLabel telefonoJLabel = new JLabel("Teléfono (&T):", SwingConstants.RIGHT);
         telefonoJLabel.setDisplayedMnemonic('T');
         JLabel edadLabel = new JLabel("Edad (&E):", SwingConstants.RIGHT);
         edadLabel.setDisplayedMnemonic('E');
      // Slider de edad entre 18 y 100 años con marcas y etiquetas visibles, Este es el componente añadido a la práctica.
         edadSlider = new JSlider(18, 100, 30);
         edadSlider.setMajorTickSpacing(10);  
         edadSlider.setMinorTickSpacing(1);   
         edadSlider.setPaintTicks(true);      
         edadSlider.setPaintLabels(true);
         
         edadValorLabel = new JLabel(edadSlider.getValue() + " años");

         add(nombreJLabel,gbc);
         gbc.gridx= 1;
         add(nombreJTextField,gbc);
         
         gbc.gridx = 0;
         gbc.gridy = 1;
         
         add(apellidosJLabel, gbc);
         
         gbc.gridx= 1;
         gbc.gridy = 1;
         add(apellidosJTextField,gbc);
         
         gbc.gridx = 0;
         gbc.gridy = 2;
         add(dniJLabel, gbc);
        
         try {
        	 MaskFormatter formaterDNIFormatter = new MaskFormatter("########U");
        	 
        	 
        	 dniJFormattedTextField = new JFormattedTextField(formaterDNIFormatter);
        	 dniJFormattedTextField.setColumns(10);
        	 dniJFormattedTextField.setFocusLostBehavior(JFormattedTextField.COMMIT_OR_REVERT);
        	 
		} catch (Exception e) {
			// TODO: handle exception
		}
         gbc.gridx = 1;
         this.add(dniJFormattedTextField,gbc);
         
         gbc.gridx = 0;
         gbc.gridy = 3;
         add(telefonoJLabel,gbc);
         gbc.gridx = 0;
         gbc.gridy = 4;   
         add(edadLabel, gbc);

         gbc.gridx = 1;
         gbc.gridy = 4;
         add(edadSlider, gbc);

         gbc.gridx = 2;
         gbc.gridy = 4;
         add(edadValorLabel, gbc);
         
         ChangeListener edadChangeListener = e -> {
        	    int edad = edadSlider.getValue();
        	    edadValorLabel.setText(edad + " años");
        	};
        	edadSlider.addChangeListener(edadChangeListener);
         
         try {
             MaskFormatter mfTelefono = new MaskFormatter("#########");
             

             telefonoJFormattedTextField = new JFormattedTextField(mfTelefono);
             telefonoJFormattedTextField.setColumns(10);
             telefonoJFormattedTextField.setFocusLostBehavior(JFormattedTextField.COMMIT_OR_REVERT);} 
         catch (Exception e) {
     			// TODO: handle exception
     		}
         
         gbc.gridx = 1;
         gbc.gridy = 3;
         add(telefonoJFormattedTextField,gbc);
         
         
         
    }
    /**
     * Crea el panel de datos del arrendador utilizando un {@link GridBagLayout},
     * configura los campos de texto, los componentes formateados y el slider de edad.
     */
    public String obtenerResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(nombreJTextField.getText()).append("\n");
        sb.append("Apellidos: ").append(apellidosJTextField.getText()).append("\n");
        sb.append("DNI: ").append(dniJFormattedTextField.getText()).append("\n");
        sb.append("Teléfono: ").append(telefonoJFormattedTextField.getText()).append("\n");
        return sb.toString();
    }
    /**
     * Comprueba que todos los campos obligatorios del arrendador
     * han sido rellenados.
     *
     * @return {@code true} si los campos mínimos son válidos; {@code false} en caso contrario.
     */
 // Comprueba que los campos obligatorios del arrendador no estén vacíos.
    public boolean esValido() {
        return !nombreJTextField.getText().isBlank()
            && !apellidosJTextField.getText().isBlank()
            && !dniJFormattedTextField.getText().isBlank()
            && !telefonoJFormattedTextField.getText().isBlank();
    }
    /**
     * Genera una cadena con el detalle de los errores de validación
     * encontrados en el formulario del arrendador.
     *
     * @return texto con una línea por cada error detectado.
     */
 // Devuelve un listado de errores de validación para mostrar al usuario.
    public String getErrores() {
        StringBuilder sb = new StringBuilder();

        if (nombreJTextField.getText().isBlank())
            sb.append("- El campo NOMBRE está vacío.\n");

        if (apellidosJTextField.getText().isBlank())
            sb.append("- El campo APELLIDOS está vacío.\n");

        if (dniJFormattedTextField.getText().isBlank())
            sb.append("- El campo DNI está vacío.\n");

        if (telefonoJFormattedTextField.getText().isBlank())
            sb.append("- El campo TELÉFONO está vacío.\n");

        return sb.toString();
    }
    
    public void reset() {
        nombreJTextField.setText("");
        apellidosJTextField.setText("");
        dniJFormattedTextField.setText("");
        telefonoJFormattedTextField.setText("");
    }


	public JTextField getNombreJTextField() {
		return nombreJTextField;
	}


	public void setNombreJTextField(JTextField nombreJTextField) {
		this.nombreJTextField = nombreJTextField;
	}


	public JTextField getApellidosJTextField() {
		return apellidosJTextField;
	}


	public void setApellidosJTextField(JTextField apellidosJTextField) {
		this.apellidosJTextField = apellidosJTextField;
	}


	public JFormattedTextField getDniJFormattedTextField() {
		return dniJFormattedTextField;
	}


	public void setDniJFormattedTextField(JFormattedTextField dniJFormattedTextField) {
		this.dniJFormattedTextField = dniJFormattedTextField;
	}


	public JFormattedTextField getTelefonoJFormattedTextField() {
		return telefonoJFormattedTextField;
	}


	public void setTelefonoJFormattedTextField(JFormattedTextField telefonoJFormattedTextField) {
		this.telefonoJFormattedTextField = telefonoJFormattedTextField;
	}
}
