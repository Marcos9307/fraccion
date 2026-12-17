package modelo;
public class Fraccion {
    //Atributos
    public int numerador;
    public int denominador;
    public String tipoFraccion;
    
    //Metodos
    @Override
    public String toString() {
        return numerador + "/" + denominador + " ["+tipoFraccion+"]";
    }
}
