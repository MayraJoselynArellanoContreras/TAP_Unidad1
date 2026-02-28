import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class VentanaInicio extends JFrame implements ActionListener {
    
    private JButton btnConvertir;
    private JRadioButton radioMillas, radioPies, radioPulgadas;
    private JCheckBox checkTodos;
    private JLabel txtKM;
    private JTextField cajaKM, cajaResultadoM, cajaResultadoP, cajaResultadoPulgadas;
    private ConversorDistancias conversor; 
    
    public VentanaInicio() {
        conversor = new ConversorDistancias();
        
        getContentPane().setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Eventos");
        setSize(200, 320);
        setLocationRelativeTo(null);
        setVisible(true);
        
        txtKM = new JLabel("Ingresa Kilometros");
        add(txtKM);
        
        cajaKM = new JTextField(5);
        cajaKM.setHorizontalAlignment(JTextField.RIGHT);
        add(cajaKM);
        
        checkTodos = new JCheckBox("<<< TODOS >>>");
        checkTodos.addActionListener(this);
        add(checkTodos);
        
        ButtonGroup bg = new ButtonGroup();
        
        radioMillas = new JRadioButton("- Millas");
        add(radioMillas);
        bg.add(radioMillas);
        cajaResultadoM = new JTextField(5);
        cajaResultadoM.setEditable(false);
        add(cajaResultadoM);
        radioMillas.addActionListener(this);
        
        radioPies = new JRadioButton("- Pies");
        add(radioPies);
        bg.add(radioPies);
        cajaResultadoP = new JTextField(5);
        cajaResultadoP.setEditable(false);
        add(cajaResultadoP);
        radioPies.addActionListener(this);
        
        radioPulgadas = new JRadioButton("- Pulgadas");
        add(radioPulgadas);
        bg.add(radioPulgadas);
        cajaResultadoPulgadas = new JTextField(5);
        cajaResultadoPulgadas.setEditable(false);
        add(cajaResultadoPulgadas);
        radioPulgadas.addActionListener(this);
        
        btnConvertir = new JButton("CONVERTIR");
        add(btnConvertir);
        btnConvertir.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double km = Double.parseDouble(cajaKM.getText());
            
            if (e.getSource() == btnConvertir) {
                if (checkTodos.isSelected()) {

                    double[] resultados = conversor.convertirTodas(km);
                    cajaResultadoM.setText(conversor.formatear(resultados[0]));
                    cajaResultadoP.setText(conversor.formatear(resultados[1]));
                    cajaResultadoPulgadas.setText(conversor.formatear(resultados[2]));
                } else if (radioMillas.isSelected()) {
                    cajaResultadoM.setText(conversor.formatear(conversor.kmAMillas(km)));
                } else if (radioPies.isSelected()) {
                    cajaResultadoP.setText(conversor.formatear(conversor.kmAPies(km)));
                } else if (radioPulgadas.isSelected()) {
                    cajaResultadoPulgadas.setText(conversor.formatear(conversor.kmAPulgadas(km)));
                }
            } else if (e.getSource() == checkTodos) {
                boolean seleccionado = checkTodos.isSelected();
                radioMillas.setEnabled(!seleccionado);
                radioPies.setEnabled(!seleccionado);
                radioPulgadas.setEnabled(!seleccionado);
                
                if (seleccionado) {
                    ButtonGroup bg = new ButtonGroup();
                    bg.add(radioMillas);
                    bg.add(radioPies);
                    bg.add(radioPulgadas);
                    bg.clearSelection();
                }
            } else if (e.getSource() == radioMillas && !checkTodos.isSelected()) {
                cajaResultadoM.setText(conversor.formatear(conversor.kmAMillas(km)));
            } else if (e.getSource() == radioPies && !checkTodos.isSelected()) {
                cajaResultadoP.setText(conversor.formatear(conversor.kmAPies(km)));
            } else if (e.getSource() == radioPulgadas && !checkTodos.isSelected()) {
                cajaResultadoPulgadas.setText(conversor.formatear(conversor.kmAPulgadas(km)));
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor ingresa un número válido", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
public class PruebaRadioButtonCheckBox {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new VentanaInicio();
			}
		});

	}

}
