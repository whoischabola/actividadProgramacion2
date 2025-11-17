import Articulos.*;
import Usuarios.Administrador;
import Usuarios.Cliente;

//
void main() {
    Articulo art = new Articulo("Camara", 2006, 2);
    Articulo art2 = new Articulo("Foco", 2019, 2);
    System.out.println(art.calcularPrecio(4, 5));
    System.out.println(art2.calcularPrecio(1, 9));
    System.out.println(art);
    System.out.println(art2);

    Libro libro = new Libro("El heroe de las eras", 2010, 2, "Brandon Sanderson", 760, Libro.genero.FANTASIA);
    System.out.println(libro);
    Libro libro2 = new Libro("Orgullo y prejuicio", 1813, 2, "Jane Austen", 448, Libro.genero.ROMANCE);
    System.out.println(libro2);
    Pelicula pelicula = new Pelicula("Regreso al futuro", 1985, 2, "Steven Spielberg", 1);
    Pelicula pelicula2 = new Pelicula("El Padrino", 1972, 3, "Francis Ford Coppola", 3);

    AlbumMusica albumMusica = new AlbumMusica("Tu crees en mi", 2022, 2, "Emilia Mernes", 8, true);
    AlbumMusica albumMusica2 = new AlbumMusica(".Mp3", 2023, 2, "Emilia Mernes", 13, true);
    System.out.println(albumMusica);
    System.out.println(albumMusica2);

    Videojuego videojuego = new Videojuego("Final Fantasy VII", 1997, 1, "Hironobu Sakaguchi", "PS4,XBOX ONE", 12);
    Videojuego videojuego2 = new Videojuego("Ghost of Tsushima", 2020, 3, "Darren Bridges", "PS4/PS5", 18);
    System.out.println(videojuego);
    System.out.println(videojuego2);

    Cliente cliente = new Cliente("Diego", "blastveintidos", 1, 22032002);
    Cliente cliente2 = new Cliente("Alba", "botasrojas", 2, 22092005);
    System.out.println(cliente);
    System.out.println(cliente2);

    Administrador administrador = new Administrador("Isabel", "bombabetis", 3, 19112005, Administrador.rol.JEFE);
    System.out.println(administrador);
    administrador.asignarArticulo(cliente, art);
    System.out.println(cliente.getArticulo());


}