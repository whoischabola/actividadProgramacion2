package articulos;
// Creamos la clase album de musica quien hereda los atributos de la clase Articulo y en adición atributos propios de su clase.
public class AlbumMusica extends Articulo {
    private String autor;
    private int numCanciones;
    private boolean single;
// Constructores completo y vacio
    public AlbumMusica(String titulo, int anyoLanzamiento, double precioPorDia, String autor, int numCanciones, boolean single) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.autor = autor;
        this.numCanciones = numCanciones;
        this.single = single;
    }

    public AlbumMusica(String autor, int numCanciones, boolean single) {
        this.autor = autor;
        this.numCanciones = numCanciones;
        this.single = single;
    }

    public AlbumMusica() {
    }

    public AlbumMusica(String titulo, int anyoLanzamiento, double precioPorDia) {
        super(titulo, anyoLanzamiento, precioPorDia);


    }
// Getters y setters
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumCanciones() {
        return numCanciones;
    }

    public void setNumCanciones(int numCanciones) {
        this.numCanciones = numCanciones;
    }

    public boolean isSingle() {
        return single;
    }

    public void setSingle(boolean single) {
        this.single = single;
    }
    // Metodo que devuelve la duración total del album dada la duracion media en minutos
    public double getDuracionTotal (double duracion) {
        return this.numCanciones * duracion;
    }
//toString
    @Override
    public String toString() {
        return "[Album]" + this.getTitulo() + ", de " + this.autor + "(" + this.getPrecioPorDia() + "€/dia)";
    }
}
