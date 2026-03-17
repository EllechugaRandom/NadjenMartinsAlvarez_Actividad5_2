public class DVD extends ItemBiblioteca {

    // Atributos
    private String director;

    // Constructor
    public DVD(String id, String titulo, String director) {
        super(id, titulo);
        this.director = director;
    }

    // Getters y Setters
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    // Métodos
    @Override
    public int getDiasMaximosPrestamo() {
        return 3;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 2.0;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Tipo: DVD" +
                " | Director: " + director;
    }
}