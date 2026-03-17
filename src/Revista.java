public class Revista extends ItemBiblioteca {

    // Atributos
    private int numeroEdicion;

    // Constructor
    public Revista(String id, String titulo, int numeroEdicion) {
        super(id, titulo);
        this.numeroEdicion = numeroEdicion;
    }

    // Getters y Setters
    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    // Métodos
    @Override
    public int getDiasMaximosPrestamo() {
        return 7;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.0;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Tipo: Revista" +
                " | Edición: " + numeroEdicion;
    }
}