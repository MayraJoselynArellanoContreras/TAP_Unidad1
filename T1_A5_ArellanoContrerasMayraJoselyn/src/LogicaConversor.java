
public class LogicaConversor {
 
	public double convertir(double valor, String op1, String op2) {
		if(op1.equals(op2)) 
			return valor;
		
		//convertir como unidad base
		double celsius = 0;
		switch (op1) {
		 case "°Centigrados": 	
			 celsius = valor;
			 break;
		 case "°Fahrenheit":
			 celsius = (valor - 32) * 5/9;
			 break;
		 case "°Kelvin": 
			 celsius = valor - 273.15;
			 break;
		 case "°Rankine":
			 celsius = (valor - 491.67) * 5/9;
			 break;
		}
		
	//convertir la base a cada unidad
		switch (op2) {
		case "°Centigrados": 	
			 return celsius;
		 case "°Fahrenheit":
			return (celsius * 9/5) +32;
		 case "°Kelvin": 
			return celsius + 273.15;
		 case "°Rankine":
			 return (celsius * 9/5) + 491.15;
		default:
			return 0;
		}
	}
	
}
