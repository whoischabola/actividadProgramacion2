package Usuarios;
// Creamos la clase usuario y sus correspondientes atributos
public class Usuario {
    private String nombreUsuario;
    private String contrasenya;
    private int id;
    private int anyoNacimiento;
// Constructor completo y vacio
    public Usuario(String nombreUsuario, String contrasenya, int id, int anyoNacimiento) {
        this.nombreUsuario = nombreUsuario;
        this.contrasenya = contrasenya;
        this.id = id;
        this.anyoNacimiento = anyoNacimiento;
    }

    public Usuario() {
    }
// Getters y setters
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenya() {
        return contrasenya;
    }

    public void setContrasenya(String contrasenya) {
        this.contrasenya = contrasenya;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnyoNacimiento() {
        return anyoNacimiento;
    }

    public void setAnyoNacimiento(int anyoNacimiento) {
        this.anyoNacimiento = anyoNacimiento;
    }

    // Metodo que devuelva true si el usuario tiene 18 años o más
        public boolean esAdulto() {
        return 2025 - this.anyoNacimiento > 18;
        }
        // Metodo que devuelve true si la contraseña tiene más de 10 caracteres
        public boolean contrasenyaSegura() {
        return this.contrasenya.length() > 10;
        }
// toString
    @Override
    public String toString() {
        return "this.nombreUsuario + (this.id)";
    }
}
