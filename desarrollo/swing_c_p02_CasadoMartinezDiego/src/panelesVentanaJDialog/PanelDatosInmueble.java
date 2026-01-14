package panelesVentanaJDialog;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeListener;
/**
 * Panel 3 del JDialog de alta:
 * recoge todos los datos del inmueble (dirección, fechas, capacidad,
 * distribución de camas, niños, imágenes y cálculo del precio mínimo).
 *
 * Se apoya en un GridBagLayout para alinear todos los componentes
 * y expone métodos de utilidad para:
 * <ul>
 *   <li>Calcular el precio mínimo.</li>
 *   <li>Generar un resumen textual de los datos.</li>
 *   <li>Validar los campos obligatorios.</li>
 *   <li>Restablecer el panel a su estado inicial.</li>
 * </ul>
 */
public class PanelDatosInmueble extends JPanel{
	
	private JTextField direccionJTextField;
	private JComboBox<String> provinciasComboBox;
	private JFormattedTextField fechaaltaFormattedTextField;
	private JFormattedTextField fechafinFormattedTextField;
	private JSpinner huespedeSpinner;
	private JSpinner dormitorioSpinner;
	private JSpinner numerobanosSpinner;
	private JSpinner numeroCamaSpinner;
	private JCheckBox ninosCheckBox;
	private JSpinner edadninoSpinner;
	private JTextField ninosTextField;
	String[] provincias = {
            "Almería","Cádiz","Córdoba","Granada","Huelva","Jaén","Málaga","Sevilla",
            "Huesca","Teruel","Zaragoza",
            "Asturias",
            "Islas Baleares",
            "Las Palmas","Santa Cruz de Tenerife",
            "Cantabria",
            "Ávila","Burgos","León","Palencia","Salamanca","Segovia","Soria","Valladolid","Zamora",
            "Albacete","Ciudad Real","Cuenca","Guadalajara","Toledo",
            "Barcelona","Girona","Lleida","Tarragona","Badajoz","Cáceres",
            "A Coruña","Lugo","Ourense","Pontevedra",
            "La Rioja",
            "Madrid",
            "Murcia",
            "Navarra",
            "Álava","Gipuzkoa","Bizkaia",
            "Valencia","Alicante","Castellón",
            "Ceuta","Melilla"};
	
	private JLabel imagenPiso1;
	private JLabel imagenPiso2;
	private JLabel imagenPiso3;
	private JTextField precioMinimoJTextField;
	private JPanel panelTipoCama1;
	private JPanel panelTipoCama2;
	private JPanel panelTipoCama3;
	private JPanel panelTipoCama4;
	private JComboBox<String> comboCama1;
	private JComboBox<String> comboCama2;
	private JComboBox<String> comboCama3;
	private JComboBox<String> comboCama4;
	private JLabel edadNinosJLabel;
	private JLabel extrasNinosJLabel;
	private String[] opcionesCama = { "Cama simple", "Cama doble", "Sofá cama" };
	private boolean bloqueaPerderFoco = false;
	
	// Panel con los datos del inmueble (dirección, fechas, capacidad y precio).
	public PanelDatosInmueble() {
		
		
		
		setBorder(BorderFactory.createTitledBorder("Datos del Inmueble"));
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		
		gbc.gridx = 0;
		gbc.gridy = 0;
		
		JLabel direccionJLabel = new JLabel("Dirección (&D):", SwingConstants.RIGHT);
        direccionJLabel.setDisplayedMnemonic('D');
        direccionJTextField = new JTextField(20);
        direccionJLabel.setLabelFor(direccionJTextField);
        
        add(direccionJLabel,gbc);
        gbc.gridx = 1;
		gbc.gridy = 0;
		add(direccionJTextField,gbc);
		
		JLabel provinciasJLabel = new JLabel("Provincia (&P):", SwingConstants.RIGHT);
        provinciasJLabel.setDisplayedMnemonic('P');
        
        provinciasComboBox = new JComboBox<String>(provincias);
        provinciasJLabel.setLabelFor(provinciasComboBox);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        
        add(provinciasJLabel, gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(provinciasComboBox,gbc);
        JLabel fechaAltaJLabel = new JLabel("Fecha alta (&F):", SwingConstants.RIGHT);
        
        DateTimeFormatter fechasDateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate hoyDate = LocalDate.now();
        LocalDate unAnoDate = hoyDate.plusDays(365);
        
        fechaaltaFormattedTextField = new JFormattedTextField(fechasDateTimeFormatter);
        fechaaltaFormattedTextField.setColumns(10);
        fechaaltaFormattedTextField.setText(hoyDate.format(fechasDateTimeFormatter));
		fechaAltaJLabel.setLabelFor(fechaaltaFormattedTextField);	
		
		gbc.gridx = 0;
        gbc.gridy = 2;
        add(fechaAltaJLabel,gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(fechaaltaFormattedTextField, gbc);
        JLabel fechaFinJLabel = new JLabel("Fecha fin (&L):", SwingConstants.RIGHT);
		fechaFinJLabel.setDisplayedMnemonic('L');
        
        fechafinFormattedTextField = new JFormattedTextField(fechasDateTimeFormatter);
        fechafinFormattedTextField.setColumns(10);
        fechafinFormattedTextField.setText(unAnoDate.format(fechasDateTimeFormatter));
		fechaFinJLabel.setLabelFor(fechafinFormattedTextField);	
		
		gbc.gridx = 0;
        gbc.gridy = 3;
        add(fechaFinJLabel,gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(fechafinFormattedTextField, gbc);
        
        
        
        JLabel huespedesJLabel = new JLabel("Nº huéspedes (&H):", SwingConstants.RIGHT);
        huespedesJLabel.setDisplayedMnemonic('H');
        huespedeSpinner = new JSpinner(new SpinnerNumberModel(1,1,8,1));
        huespedesJLabel.setLabelFor(huespedeSpinner);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(huespedesJLabel,gbc);
        gbc.gridx = 1;
        gbc.gridy = 4;
        add(huespedeSpinner,gbc);
        
        JLabel dormitorioJLabel = new JLabel("Nº Dormitorios (&O):", SwingConstants.RIGHT);
        dormitorioJLabel.setDisplayedMnemonic('O');
        dormitorioSpinner = new JSpinner(new SpinnerNumberModel(1,1,4,1));
        dormitorioJLabel.setLabelFor(dormitorioSpinner);
        
        gbc.gridx = 0;
        gbc.gridy = 5;
        add(dormitorioJLabel,gbc);
        gbc.gridx = 1;
        gbc.gridy = 5;
        add(dormitorioSpinner,gbc);
        
        JLabel banosJLabel = new JLabel("Nº Baños (&B):", SwingConstants.RIGHT);
        banosJLabel.setDisplayedMnemonic('B');
        numerobanosSpinner= new JSpinner(new SpinnerNumberModel(1,1,3,1));
        banosJLabel.setLabelFor(numerobanosSpinner);
        
        gbc.gridx = 0;
        gbc.gridy = 6;
        add(banosJLabel,gbc);
        gbc.gridx = 1;
        gbc.gridy = 6;
        add(numerobanosSpinner,gbc);
        
        JLabel camasJLabel = new JLabel("Nº Camas (&C):", SwingConstants.RIGHT);
        camasJLabel.setDisplayedMnemonic('C');
        numeroCamaSpinner= new JSpinner(new SpinnerNumberModel(1,1,4,1));
        camasJLabel.setLabelFor(numeroCamaSpinner);
        
        gbc.gridx = 0;
        gbc.gridy = 7;
        add(camasJLabel,gbc);
        gbc.gridx = 1;
        gbc.gridy = 7;
        add(numeroCamaSpinner,gbc);
        
        JLabel tiposCamaJLabel = new JLabel("Tipo de camas:", SwingConstants.RIGHT);
        JPanel panelCamasJPanel = new JPanel();
        
       
        
        gbc.gridx = 0;
        gbc.gridy = 8;
        add(tiposCamaJLabel,gbc);
        gbc.gridx = 1;
        gbc.gridy = 8;
        add(panelCamasJPanel,gbc);
        
        GridBagConstraints gbcCamas = new GridBagConstraints();
        gbcCamas.insets = new Insets(3, 3, 3, 3);
        gbcCamas.anchor = GridBagConstraints.WEST;
        
        panelTipoCama1 = new JPanel();
        panelTipoCama2 = new JPanel();
        panelTipoCama3 = new JPanel();
        panelTipoCama4 = new JPanel();
        panelTipoCama1.add(new JLabel("Cama 1:"));
        panelTipoCama2.add(new JLabel("Cama 2:"));
        panelTipoCama3.add(new JLabel("Cama 3:"));
        panelTipoCama4.add(new JLabel("Cama 4:"));
        comboCama1 = new JComboBox<>(opcionesCama);
        panelTipoCama1.add(comboCama1);
        comboCama2 = new JComboBox<>(opcionesCama);
        panelTipoCama2.add(comboCama2);
        comboCama3 = new JComboBox<>(opcionesCama);
        panelTipoCama3.add(comboCama3);
        comboCama4 = new JComboBox<>(opcionesCama);
        panelTipoCama4.add(comboCama4);
        ninosCheckBox = new JCheckBox("¿Hay niños?");
        gbcCamas.gridx = 0;
        
        ActionListener infoNinosActionListener = e -> mostrarInfoNinos();
        ninosCheckBox.addActionListener(infoNinosActionListener);

        gbcCamas.gridy = 0;
        panelCamasJPanel.add(panelTipoCama1, gbcCamas);
        gbcCamas.gridy = 1;
        panelCamasJPanel.add(panelTipoCama2, gbcCamas);
        gbcCamas.gridy = 2;
        panelCamasJPanel.add(panelTipoCama3, gbcCamas);
        gbcCamas.gridy = 3;
        panelCamasJPanel.add(panelTipoCama4, gbcCamas);
        panelTipoCama1.setVisible(true);
        panelTipoCama2.setVisible(false);
        panelTipoCama3.setVisible(false);
        panelTipoCama4.setVisible(false);
        
        ChangeListener mostrarPanelCamActionListener = e -> verPanelCama();
        numeroCamaSpinner.addChangeListener(mostrarPanelCamActionListener);
        
        gbc.gridx = 0;
		gbc.gridy = 9;
		gbc.gridwidth = 2; 
		add(ninosCheckBox, gbc);
		gbc.gridwidth = 1;
		
		edadNinosJLabel = new JLabel("Edad niños:", SwingConstants.RIGHT);
		edadninoSpinner = new JSpinner(new SpinnerNumberModel(0,0,10,1));
		edadNinosJLabel.setLabelFor(edadninoSpinner);
		
		gbc.gridx = 0;
		gbc.gridy = 10;
		add(edadNinosJLabel, gbc);
		edadNinosJLabel.setVisible(false);

		gbc.gridx = 1;
		gbc.gridy = 10;
		add(edadninoSpinner, gbc);
		edadninoSpinner.setVisible(false);
		
		extrasNinosJLabel = new JLabel("Extras niños:", SwingConstants.RIGHT);
		ninosTextField = new JTextField(20);
		extrasNinosJLabel.setLabelFor(ninosTextField);
		
		gbc.gridx = 0;
		gbc.gridy = 11;
		add(extrasNinosJLabel, gbc);
		extrasNinosJLabel.setVisible(false);

		gbc.gridx = 1;
		gbc.gridy = 11;
		add(ninosTextField, gbc);
		ninosTextField.setVisible(false);
		
		
		
		ninosTextField.addFocusListener(new FocusAdapter() {
		    @Override
		    public void focusGained(FocusEvent e) {
		       mostrarExtras();
		    }

		    @Override
		    public void focusLost(FocusEvent e) {
		    	if (!bloqueaPerderFoco) {
		            ninosTextField.setText("");  
		        }

		    }
		});
		JPanel panelImganesPisoJPanel = new JPanel();
		panelImganesPisoJPanel.setBorder(BorderFactory.createTitledBorder("Imagenes Piso"));
		
		ImageIcon iconoPiso1 = new ImageIcon(getClass().getResource("/recursos/piso1.jpg"));
		Image imgPiso1 = iconoPiso1.getImage().getScaledInstance(160, 130, Image.SCALE_SMOOTH);
		ImageIcon iconoPiso1escaladoIcon = new ImageIcon(imgPiso1);
		
		ImageIcon iconoPiso2 = new ImageIcon(getClass().getResource("/recursos/piso2.jpg"));
		Image imgPiso2 = iconoPiso2.getImage().getScaledInstance(160, 130, Image.SCALE_SMOOTH);
		ImageIcon iconoPiso2escaladoIcon = new ImageIcon(imgPiso2);
		ImageIcon iconoPiso3 = new ImageIcon(getClass().getResource("/recursos/piso3.jpg"));
		Image imgPiso3 = iconoPiso3.getImage().getScaledInstance(160, 130, Image.SCALE_SMOOTH);
		ImageIcon iconoPiso3escaladoIcon = new ImageIcon(imgPiso3);
		
		imagenPiso1 = new JLabel(iconoPiso1escaladoIcon);
		imagenPiso2 = new JLabel(iconoPiso2escaladoIcon);
		imagenPiso3 = new JLabel(iconoPiso3escaladoIcon);
		panelImganesPisoJPanel.add(imagenPiso1);
		panelImganesPisoJPanel.add(imagenPiso2);
		panelImganesPisoJPanel.add(imagenPiso3);
		
		gbc.gridx = 0;
		gbc.gridy = 12;
		gbc.gridwidth = 2;
		add(panelImganesPisoJPanel, gbc);
		gbc.gridwidth=1;
		
		JLabel precioMinimoJLabel = new JLabel("Precio mínimo (€):", SwingConstants.RIGHT);
		precioMinimoJTextField = new JTextField(20);
		precioMinimoJTextField.setEditable(false);
		
		gbc.gridx = 0;
		gbc.gridy = 13;
		add(precioMinimoJLabel, gbc);

		gbc.gridx = 1;
		gbc.gridy = 13;
		add(precioMinimoJTextField, gbc);
		
		//Añado a todos los componentes que intervienen en el precio el Listener del calcular del precio minimo
		huespedeSpinner.addChangeListener(e -> calcularPrecioMinimo());
		dormitorioSpinner.addChangeListener(e -> calcularPrecioMinimo());
		numerobanosSpinner.addChangeListener(e -> calcularPrecioMinimo());
		numeroCamaSpinner.addChangeListener(e -> calcularPrecioMinimo());
		edadninoSpinner.addChangeListener(e -> calcularPrecioMinimo());
		comboCama1.addActionListener(e -> calcularPrecioMinimo());
		comboCama2.addActionListener(e -> calcularPrecioMinimo());
		comboCama3.addActionListener(e -> calcularPrecioMinimo());
		comboCama4.addActionListener(e -> calcularPrecioMinimo());
		
		
		ninosCheckBox.addActionListener(e -> calcularPrecioMinimo());
		
		numeroCamaSpinner.addChangeListener(e -> calcularPrecioMinimo());
		
	}
	
	private void verPanelCama() {
	    int num = (Integer) numeroCamaSpinner.getValue();

	    panelTipoCama1.setVisible(num >= 1);
	    panelTipoCama2.setVisible(num >= 2);
	    panelTipoCama3.setVisible(num >= 3);
	    panelTipoCama4.setVisible(num >= 4);
	    revalidate();
	    repaint();
	}
	
	private void mostrarInfoNinos() {
		if (ninosCheckBox.isSelected()) {
			edadNinosJLabel.setVisible(true);
			edadninoSpinner.setVisible(true);
			extrasNinosJLabel.setVisible(true);
			ninosTextField.setVisible(true);
			
		}else {
			edadNinosJLabel.setVisible(false);
			edadninoSpinner.setVisible(false);
			extrasNinosJLabel.setVisible(false);
			ninosTextField.setVisible(false);
		}
		
	}
	
	private void mostrarExtras() {
		int edadInteger = (int) edadninoSpinner.getValue();
		if (edadInteger <= 3) {
			ninosTextField.setText("Cuna");
		}else {
			ninosTextField.setText("cama supletoria pequeña");
		}
	}
	 /**
     * Recalcula el precio mínimo del inmueble en función del número de huéspedes,
     * dormitorios, baños, camas y extras seleccionados.
     *
     * El resultado se muestra en el campo correspondiente del formulario.
     */
	public void calcularPrecioMinimo() {
	    int precio = 30; 

	    int huespedes = (Integer) huespedeSpinner.getValue();
	    int dormitorios = (Integer) dormitorioSpinner.getValue();
	    int banos = (Integer) numerobanosSpinner.getValue();
	    int camas = (Integer) numeroCamaSpinner.getValue();

	    precio += huespedes * 5;
	    precio += dormitorios * 10;
	    precio += banos * 7;
	    precio += camas * 3;

	    for (int i = 1; i <= camas; i++) {
	        JComboBox<String> combo = null;

	        switch (i) {
	            case 1 -> combo = comboCama1;
	            case 2 -> combo = comboCama2;
	            case 3 -> combo = comboCama3;
	            case 4 -> combo = comboCama4;
	        }
	        if (combo != null) {
	            String tipo = (String) combo.getSelectedItem();
	            if ("Cama doble".equals(tipo)) {
	                precio += 5;
	            } else if ("Sofá cama".equals(tipo)) {
	                precio += 4;
	            } else if ("Cama simple".equals(tipo)) {
	                precio += 2;
	            }
	        }
	    }
	    if (ninosCheckBox.isSelected()) {
	        int edad = (Integer) edadninoSpinner.getValue();

	        if (edad >= 0 && edad <= 3) precio += 10;
	        else if (edad >= 4 && edad <= 10) precio += 5;
	    }

	    precioMinimoJTextField.setText(precio + " €");
	}
	/**
     * Construye un resumen en texto plano con los datos del inmueble,
     * incluyendo dirección, fechas, capacidad y precio calculado.
     *
     * @return resumen formateado de los datos del inmueble.
     */
	public String obtenerResumen() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("Dirección: ").append(direccionJTextField.getText()).append("\n");
	    sb.append("Provincia: ").append(provinciasComboBox.getSelectedItem()).append("\n");
	    sb.append("Fecha alta: ").append(fechaaltaFormattedTextField.getText()).append("\n");
	    sb.append("Fecha fin: ").append(fechafinFormattedTextField.getText()).append("\n");
	    sb.append("Nº huéspedes: ").append(huespedeSpinner.getValue()).append("\n");
	    sb.append("Nº dormitorios: ").append(dormitorioSpinner.getValue()).append("\n");
	    sb.append("Nº baños: ").append(numerobanosSpinner.getValue()).append("\n");
	    sb.append("Nº camas: ").append(numeroCamaSpinner.getValue()).append("\n");
	    
	  //Mismo que he utilizado para calcular el precio
	    int numCamas = (Integer) numeroCamaSpinner.getValue();
	    for (int i = 1; i <= numCamas; i++) {
	        JComboBox<String> combo = switch (i) {
	            case 1 -> comboCama1;
	            case 2 -> comboCama2;
	            case 3 -> comboCama3;
	            case 4 -> comboCama4;
	            default -> null;
	        };
	        if (combo != null) {
	            sb.append("Cama ").append(i).append(": ")
	              .append(combo.getSelectedItem()).append("\n");
	        }
	    }
	    sb.append("¿Hay niños?: ").append(ninosCheckBox.isSelected() ? "Sí" : "No").append("\n");
	    sb.append("Edad niños: ").append(edadninoSpinner.getValue()).append("\n");
	    sb.append("Extras niños: ").append(ninosTextField.getText()).append("\n");
	    sb.append("Precio mínimo: ").append(precioMinimoJTextField.getText()).append("\n");
	    return sb.toString();
	}
	
	public boolean esValido() {
	    boolean ok =
	        !direccionJTextField.getText().isBlank()
	        && provinciasComboBox.getSelectedIndex() >= 0
	        && !fechaaltaFormattedTextField.getText().isBlank()
	        && !fechafinFormattedTextField.getText().isBlank();

	    
	    if (ninosCheckBox.isSelected() && ninosTextField.getText().isBlank()) {
	        ok = false;
	    }

	    return ok;
	}
	
	public String getErrores() {
	    StringBuilder sb = new StringBuilder();

	    if (direccionJTextField.getText().isBlank())
	        sb.append("- La DIRECCIÓN está vacía.\n");

	    if (provinciasComboBox.getSelectedIndex() < 0)
	        sb.append("- No se ha seleccionado PROVINCIA.\n");

	    if (fechaaltaFormattedTextField.getText().isBlank())
	        sb.append("- La FECHA DE ALTA está vacía.\n");

	    if (fechafinFormattedTextField.getText().isBlank())
	        sb.append("- La FECHA DE FIN está vacía.\n");

	    if (ninosCheckBox.isSelected() && ninosTextField.getText().isBlank())
	        sb.append("- Hay niños, pero no se han indicado los EXTRAS.\n");

	    return sb.toString();
	}
	
	public void reset() {

	    direccionJTextField.setText("");
	    fechaaltaFormattedTextField.setText("");
	    fechafinFormattedTextField.setText("");
	    provinciasComboBox.setSelectedIndex(0);
	    huespedeSpinner.setValue(1);
	    dormitorioSpinner.setValue(1);
	    numerobanosSpinner.setValue(1);
	    numeroCamaSpinner.setValue(1);
	    comboCama1.setSelectedIndex(0);
	    comboCama2.setSelectedIndex(0);
	    comboCama3.setSelectedIndex(0);
	    comboCama4.setSelectedIndex(0);
	    panelTipoCama1.setVisible(true);
	    panelTipoCama2.setVisible(false);
	    panelTipoCama3.setVisible(false);
	    panelTipoCama4.setVisible(false);
	    ninosCheckBox.setSelected(true);
	    edadninoSpinner.setValue(1);
	    edadninoSpinner.setEnabled(true);
	    ninosTextField.setText("");
	    
	    precioMinimoJTextField.setText("");
	    calcularPrecioMinimo();
	}



	public void bloqueaPerderFoco(boolean bloquear) {
	    this.bloqueaPerderFoco = bloquear;
	}

	public JTextField getDireccionJTextField() {
		return direccionJTextField;
	}


	public void setDireccionJTextField(JTextField direccionJTextField) {
		this.direccionJTextField = direccionJTextField;
	}


	public JComboBox<String> getProvinciasComboBox() {
		return provinciasComboBox;
	}


	public void setProvinciasComboBox(JComboBox<String> provinciasComboBox) {
		this.provinciasComboBox = provinciasComboBox;
	}


	public JFormattedTextField getFechaaltaFormattedTextField() {
		return fechaaltaFormattedTextField;
	}


	public void setFechaaltaFormattedTextField(JFormattedTextField fechaaltaFormattedTextField) {
		this.fechaaltaFormattedTextField = fechaaltaFormattedTextField;
	}


	public JFormattedTextField getFechafinFormattedTextField() {
		return fechafinFormattedTextField;
	}


	public void setFechafinFormattedTextField(JFormattedTextField fechafinFormattedTextField) {
		this.fechafinFormattedTextField = fechafinFormattedTextField;
	}


	public JSpinner getHuespedeSpinner() {
		return huespedeSpinner;
	}


	public void setHuespedeSpinner(JSpinner huespedeSpinner) {
		this.huespedeSpinner = huespedeSpinner;
	}


	public JSpinner getDormitorioSpinner() {
		return dormitorioSpinner;
	}


	public void setDormitorioSpinner(JSpinner dormitorioSpinner) {
		this.dormitorioSpinner = dormitorioSpinner;
	}


	public JSpinner getNumerobanosSpinner() {
		return numerobanosSpinner;
	}


	public void setNumerobanosSpinner(JSpinner numerobanosSpinner) {
		this.numerobanosSpinner = numerobanosSpinner;
	}


	public JSpinner getNumeroCamaSpinner() {
		return numeroCamaSpinner;
	}


	public void setNumeroCamaSpinner(JSpinner numeroCamaSpinner) {
		this.numeroCamaSpinner = numeroCamaSpinner;
	}


	public JCheckBox getNinosCheckBox() {
		return ninosCheckBox;
	}


	public void setNinosCheckBox(JCheckBox ninosCheckBox) {
		this.ninosCheckBox = ninosCheckBox;
	}


	public JSpinner getEdadninoSpinner() {
		return edadninoSpinner;
	}


	public void setEdadninoSpinner(JSpinner edadninoSpinner) {
		this.edadninoSpinner = edadninoSpinner;
	}


	public JTextField getNinosTextField() {
		return ninosTextField;
	}


	public void setNinosTextField(JTextField ninosTextField) {
		this.ninosTextField = ninosTextField;
	}





	public JLabel getImagenPiso1() {
		return imagenPiso1;
	}


	public void setImagenPiso1(JLabel imagenPiso1) {
		this.imagenPiso1 = imagenPiso1;
	}


	public JLabel getImagenPiso2() {
		return imagenPiso2;
	}


	public void setImagenPiso2(JLabel imagenPiso2) {
		this.imagenPiso2 = imagenPiso2;
	}


	public JLabel getImagenPiso3() {
		return imagenPiso3;
	}


	public void setImagenPiso3(JLabel imagenPiso3) {
		this.imagenPiso3 = imagenPiso3;
	}


	public JTextField getPrecioMinimoJTextField() {
		return precioMinimoJTextField;
	}


	public void setPrecioMinimoJTextField(JTextField precioMinimoJTextField) {
		this.precioMinimoJTextField = precioMinimoJTextField;
	}

}
