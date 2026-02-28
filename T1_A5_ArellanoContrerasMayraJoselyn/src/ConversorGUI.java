import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class VentanaInicio extends JFrame  implements ActionListener{
	JComboBox<String> comboTemp1, comboTemp2;
	JTextField txtGrados, txtResultado;
	LogicaConversor logica = new LogicaConversor();
	
	public VentanaInicio() {

		getContentPane().setLayout(new FlowLayout());
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Conversor");
		setSize(290, 150);
		setLocationRelativeTo(null);
		setVisible(true);
		
		JLabel txtConvertir = new JLabel("Convertir");
		add(txtConvertir);
		txtGrados = new JTextField(10);
		txtGrados.addActionListener(this);
		add(txtGrados);
		
		comboTemp1 = new JComboBox<String>();
		comboTemp1.addItem("°Centigrados");
		comboTemp1.addItem("°Fahrenheit");
		comboTemp1.addItem("°Kelvin");
		comboTemp1.addItem("°Rankine"); 
		add(comboTemp1);
		
		JLabel txtConvertirA = new JLabel("A ");
		add(txtConvertirA);
		
		comboTemp2 = new JComboBox<String>();
		comboTemp2.addItem("°Centigrados");
		comboTemp2.addItem("°Fahrenheit");
		comboTemp2.addItem("°Kelvin");
		comboTemp2.addItem("°Rankine");
		add(comboTemp2);
		
		JLabel txtIgual = new JLabel(" = ");
		add(txtIgual);
		
		txtResultado = new JTextField(10);
		txtResultado.setEditable(false);
		add(txtResultado);
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
String input = txtGrados.getText().trim();
        
        if (input.isEmpty()) {
            txtResultado.setText("");
            return;
        }

        try {

            double valor = Double.parseDouble(input);
            String de = (String) comboTemp1.getSelectedItem();
            String a = (String) comboTemp2.getSelectedItem();

            double res = logica.convertir(valor, de, a);
            

            txtResultado.setText(String.format("%.2f", res));
            
        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this, 
                "Por favor, ingrese solo números válidos (ej: 25.5)", 
                "Error de formato", 
                JOptionPane.ERROR_MESSAGE);
        }
	}
}
public class ConversorGUI {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new VentanaInicio();
			}
		});

	}

}
