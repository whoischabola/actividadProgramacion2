package usuarios;
// Importamos metodos de la clase Articulo para realizar formulas posteriormente
import articulos.Articulo;
// Creamos la clase Cliente que hereda atributos de Usuario y tambien creamos atributos correspondientes a su clase
public class Cliente extends Usuario {
    private Articulo articulo;
    private int numSocio;
// Constructor completo y vacio
    public Cliente(String nombreUsuario, String contrasenya, int id, int anyoNacimiento, Articulo articulo, int numSocio) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);
        this.articulo = articulo;
        this.numSocio = numSocio;
    }

    public Cliente(Articulo articulo, int numSocio) {
        this.articulo = articulo;
        this.numSocio = numSocio;
    }

    public Cliente() {
    }

    public Cliente(String nombreUsuario, String contrasenya, int id, int anyoNacimiento) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);


    }

    public Articulo getArticulo() {
        return articulo;
    }
// Getters y setters
    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public int getNumSocio() {
        return numSocio;
    }

    public void setNumSocio(int numSocio) {
        this.numSocio = numSocio;
    }
    // Metodo que devuelve el precio total para un numero de articulos y un numero de dias, teniendo en cuenta el articulo especifico del cliente
    public double calcularPrecio(int numArticulos, int dias) {
        return this.getArticulo().calcularPrecio(numArticulos, dias);
    }
// toString
    @Override
    public String toString() {
        return " Cliente " + this.getNombreUsuario() + "(" + this.getId() + ")";
    }
}
