import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class LabMasterPrincipal extends JFrame implements ActionListener {

    private JDesktopPane desktopPane;
    private JInternalFrame ventanaRegistroLab;


    private JMenu menuArchivo, menuPacientes, menuConsultas, menuReportes;
    private JMenuItem itemNuevoRegistro, itemGuardar, itemImprimir, itemSalir;
    private JMenuItem itemBuscarPaciente;

    private JButton btnNuevo, btnGuardar, btnImprimir, btnCancelar;

    public LabMasterPrincipal() {
        super("Lab Master - Sistema de Laboratorio");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        crearMenu();
        crearToolBar();
        crearDesktopPane();
        crearVentanaRegistroInterna();

        setVisible(true);
    }

    private void crearMenu() {
        JMenuBar barraMenu = new JMenuBar();

        menuArchivo = new JMenu("Archivo");
        itemNuevoRegistro = new JMenuItem("Nuevo Registro (F4)");
        itemNuevoRegistro.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F4, 0));
        itemNuevoRegistro.addActionListener(this);

        itemGuardar = new JMenuItem("Guardar (F2)");
        itemGuardar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F2, 0));
        itemGuardar.addActionListener(this);

        itemImprimir = new JMenuItem("Imprimir Recibo (F10)");
        itemImprimir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F10, 0));

        itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> System.exit(0));

        menuArchivo.add(itemNuevoRegistro);
        menuArchivo.add(itemGuardar);
        menuArchivo.addSeparator();
        menuArchivo.add(itemImprimir);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        menuPacientes = new JMenu("Pacientes");
        itemBuscarPaciente = new JMenuItem("Buscar Paciente");
        menuPacientes.add(itemBuscarPaciente);

        menuConsultas = new JMenu("Consultas");
        menuReportes = new JMenu("Reportes");

        barraMenu.add(menuArchivo);
        barraMenu.add(menuPacientes);
        barraMenu.add(menuConsultas);
        barraMenu.add(menuReportes);

        setJMenuBar(barraMenu);
    }

    private void crearToolBar() {
        JToolBar toolBar = new JToolBar("Herramientas");
        toolBar.setFloatable(false);

        btnNuevo = new JButton("Nuevo");
        btnNuevo.setToolTipText("Nuevo registro (F4)");
        btnNuevo.addActionListener(this);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setToolTipText("Guardar entrada (F2)");

        btnImprimir = new JButton("Imprimir");
        btnImprimir.setToolTipText("Imprimir recibo");

        btnCancelar = new JButton("Cancelar");

        toolBar.add(btnNuevo);
        toolBar.add(btnGuardar);
        toolBar.add(btnImprimir);
        toolBar.addSeparator();
        toolBar.add(btnCancelar);


        add(toolBar, BorderLayout.NORTH);
    }

    private void crearDesktopPane() {
        desktopPane = new JDesktopPane();
        add(desktopPane, BorderLayout.CENTER);
    }

    private void crearVentanaRegistroInterna() {
        ventanaRegistroLab = new JInternalFrame("Registro de Exámenes / Booking", true, true, true, true);
        ventanaRegistroLab.setSize(950, 620);
        ventanaRegistroLab.setLocation(20, 20);

        JPanel contenedorPrincipal = new JPanel(new BorderLayout(5, 5));

        JToolBar barraInterna = new JToolBar();
        barraInterna.setFloatable(false);
        String[] botones = {"Add", "Edit", "Back", "Next", "List", "Save", "Print", "Test", "Cancel", "Slip", "Exit"};
        for (String texto : botones) {
            JButton btn = new JButton(texto);
            barraInterna.add(btn);
        }
        contenedorPrincipal.add(barraInterna, BorderLayout.NORTH);


        JPanel panelPaciente = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;

        int fila = 0;

        // Fila 1
        agregarLabelYCampo(panelPaciente, gbc, "Patient ID", new JTextField(10), 0, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Date", new JTextField(10), 3, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Time (hh:mm)", new JTextField(6), 6, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Lab No", new JTextField(10), 9, fila);
        fila++;

        agregarLabelYCampo(panelPaciente, gbc, "Name", new JTextField(25), 0, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Sex", crearComboSexo(), 4, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Age", new JTextField(4), 6, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Mons", new JTextField(3), 8, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Days", new JTextField(3), 10, fila);
        fila++;

        // Fila 3
        agregarLabelYCampo(panelPaciente, gbc, "Referred By", new JTextField(20), 0, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Panel Code", new JTextField(10), 4, fila);
        agregarLabelYCampo(panelPaciente, gbc, "Panel ID", new JTextField(10), 7, fila);
        agregarLabelYCampo(panelPaciente, gbc, "e-mail", new JTextField(25), 10, fila);
        fila++;

        contenedorPrincipal.add(panelPaciente, BorderLayout.NORTH);


        JPanel panelCentro = new JPanel(new BorderLayout());


        String[] columnas = {"Test ID", "Test Name", "Rates", "Disc %", "Discount Amount", "Tax(%)", "Tax Amt"};
        Object[][] datosEjemplo = {};
        JTable tablaExamenes = new JTable(datosEjemplo, columnas);
        JScrollPane scrollTabla = new JScrollPane(tablaExamenes);
        panelCentro.add(scrollTabla, BorderLayout.CENTER);


        JPanel panelTotales = new JPanel(new GridLayout(6, 2, 5, 5));
        panelTotales.setBorder(BorderFactory.createTitledBorder("Totales"));
        String[] etiquetas = {"Total Amt", "Concession", "Home Collection", "Tax Amt", "Net Amt", "Balance"};
        for (String etiq : etiquetas) {
            panelTotales.add(new JLabel(etiq + ":"));
            panelTotales.add(new JTextField(12));
        }
        panelCentro.add(panelTotales, BorderLayout.EAST);

        contenedorPrincipal.add(panelCentro, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelInferior.add(new JLabel("Home Collection:"));
        panelInferior.add(new JTextField(8));
        panelInferior.add(new JLabel("   Paid:"));
        panelInferior.add(new JTextField(8));
        panelInferior.add(new JLabel("   Pay Type:"));
        JComboBox<String> comboPago = new JComboBox<>(new String[]{"CASH", "CARD", "TRANSFER"});
        panelInferior.add(comboPago);
        panelInferior.add(new JLabel("   Receipt No.:"));
        panelInferior.add(new JTextField(10));

        contenedorPrincipal.add(panelInferior, BorderLayout.SOUTH);


        JLabel lblAtajos = new JLabel(" F1:Select Test   F2:Save   F4:New Booking   F10:Print Receipt   * Time in 24 Hours ", SwingConstants.CENTER);
        lblAtajos.setForeground(new Color(0, 80, 180));
        lblAtajos.setFont(new Font("SansSerif", Font.PLAIN, 12));
        contenedorPrincipal.add(lblAtajos, BorderLayout.PAGE_END);

        ventanaRegistroLab.add(contenedorPrincipal);
        ventanaRegistroLab.setVisible(false); 
        desktopPane.add(ventanaRegistroLab);
    }

    private JComboBox<String> crearComboSexo() {
        return new JComboBox<>(new String[]{"MALE", "FEMALE", "OTHER"});
    }

    private void agregarLabelYCampo(JPanel panel, GridBagConstraints gbc, String etiqueta, JComponent campo, int col, int row) {
        gbc.gridx = col;
        gbc.gridy = row;
        panel.add(new JLabel(etiqueta + ":"), gbc);

        gbc.gridx = col + 1;
        panel.add(campo, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();

        if (fuente == itemNuevoRegistro || fuente == btnNuevo) {
            ventanaRegistroLab.setVisible(true);
            try {
                ventanaRegistroLab.setSelected(true);
            } catch (java.beans.PropertyVetoException ex) {

            }
        }
       
    }
    
}
public class PruebaClase{
	

    public static void main(String[] args) {
    	SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new  LabMasterPrincipal();
			}
		});
    }
}