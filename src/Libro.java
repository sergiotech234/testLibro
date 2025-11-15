public class Libro {
    private String titulo;
    private String autor;
    private int anio;

    //Creamos los metodos de get y setter para que el usuario pueda ver el libro que ingrese en el main
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
    //Creamos el metedo mostrarInformacion el cual hace que el usuario pueda ver la informacion que haya introducido.
    public void mostarinformacion(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + anio);
    }
}