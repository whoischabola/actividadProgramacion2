package usuarios;

import articulos.Articulo;

// Creamos la clase Administrador que hereda atributos de la clase Usuario y a su vez creamos atributos propios de su clase
public class Administrador extends Usuario {
    // aisgnar tipos al atributo de rol con un enumerado
    public enum rol {JEFE, VENDEDOR};
    private rol rol;
// Constructor completo y vacio
    public Administrador(String nombreUsuario, String contrasenya, int id, int anyoNacimiento, rol rol) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);
        this.rol = rol;
    }

    public Administrador(rol rol) {
        this.rol = rol;
    }

    public Administrador() {
    }

    public Administrador(String nombreUsuario, String contrasenya, int id, int anyoNacimiento) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);


    }
// Getters y setters
    public rol getRol() {
        return rol;
    }

    public void setRol(rol rol) {
        this.rol = rol;
    }
    // Metodo para asignar un articulo a un usuario
    public void asignarArticulo(Cliente cliente, Articulo articulo) {
        cliente.setArticulo(articulo);
    }
    // Metodo para eliminar el articulo del usuario
    public void retirarArticulo(Cliente cliente) {
        cliente.setArticulo(null);
    }
// toString
    @Override
    public String toString() {
        return " Administrador " + this.getNombreUsuario() + "(" + this.getId() + ")";
    }
}
