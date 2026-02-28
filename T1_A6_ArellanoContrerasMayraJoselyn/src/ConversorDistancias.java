public class ConversorDistancias {
    private final double MILLAS_POR_KM = 1.60934;
    private final double PIES_POR_KM = 3280.84;
    private final double PULGADAS_POR_KM = 39370.1;
    
    public ConversorDistancias() {
    }

    public double kmAMillas(double kilometros) {
        return kilometros / MILLAS_POR_KM;
    }

    public double kmAPies(double kilometros) {
        return kilometros * PIES_POR_KM;
    }

    public double kmAPulgadas(double kilometros) {
        return kilometros * PULGADAS_POR_KM;
    }
    
    public double[] convertirTodas(double kilometros) {
        double[] resultados = new double[3];
        resultados[0] = kmAMillas(kilometros);
        resultados[1] = kmAPies(kilometros);
        resultados[2] = kmAPulgadas(kilometros);
        return resultados;
    }

    public String formatear(double valor) {
        return String.format("%.2f", valor);
    }
}