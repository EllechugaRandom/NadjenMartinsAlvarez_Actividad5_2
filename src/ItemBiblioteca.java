public abstract class ItemBiblioteca {
    // Atributos
    private String id;
    private String titulo;
    private boolean estadoPrestado;

    // Constructor
    public ItemBiblioteca(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.estadoPrestado = false;
    }
    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isEstadoPrestado() {
        return estadoPrestado;
    }

    // Métodos

    public void prestar() {
        estadoPrestado = true;
    }

    public void devolver() {
        estadoPrestado = false;
    }

    // Métodos abstractos
    public abstract double calcularMulta(int diasRetraso);

    public abstract int getDiasMaximosPrestamo();

    // toString
    @Override
    public String toString() {
        return "ID: " + id +
                " | Título: " + titulo +
                " | Estado: " + (estadoPrestado ? "Prestado" : "Disponible");
    }
}