public class TestLibro {
    public static void main(String[] args) {
        Libro libro1 = new Libro();
        libro1.setTitulo("Titulo 1");
        libro1.setAutor("Autor 1");
        libro1.setAnio(2001);

        //libro1.mostarinformacion();
        System.out.println("Informacion objeto libro 1");
        System.out.println("Titulo: " + libro1.getTitulo());
        System.out.println("Autor: " + libro1.getAutor());
        System.out.println("Año: " + libro1.getAnio());
    }
}