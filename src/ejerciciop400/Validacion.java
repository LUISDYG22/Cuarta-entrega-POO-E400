package ejerciciop400;

/**
 *
 * @author Luis Daniel Yepez G
 */
public class Validacion {
    public static double calcularDivision(double numerador, double denominador) {
        double cociente = 0; 
    try {
        if (denominador >0){
            return cociente = numerador/denominador;
        } 
    }
    catch (ArithmeticException e) {
        }
    return cociente;
    }
    public static String obtenerTexto(String Mensaje){
        try {
            if (Mensaje.isEmpty()==false){
                return Mensaje;
            }
        }   
        catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        return "Texto Vacío";
    }
}
