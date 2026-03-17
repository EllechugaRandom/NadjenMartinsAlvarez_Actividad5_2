public class Libro extends ItemBiblioteca {
    // Atributos
    private String autor;

    // Constructor
    public Libro(String id, String titulo, String autor) {
        super(id, titulo);
        this.autor = autor;
    }

    // Getters y Setters
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Métodos
    @Override
    public int getDiasMaximosPrestamo() {
        return 14;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 0.5;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Tipo: Libro" +
                " | Autor: " + autor;
    }
}