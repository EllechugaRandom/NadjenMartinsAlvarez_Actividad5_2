import java.util.ArrayList;
import java.util.Scanner;

public class GestorMediateca {

    private ArrayList<ItemBiblioteca> catalogo = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {

        int opcion;

        do {
            System.out.println("\n--- MENÚ MEDIATECA ---");
            System.out.println("1. Mostrar catálogo");
            System.out.println("2. Añadir ítem");
            System.out.println("3. Modificar título");
            System.out.println("4. Prestar ítem");
            System.out.println("5. Devolver ítem");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    mostrarCatalogo();
                    break;
                case 2:
                    añadirItem();
                    break;
                case 3:
                    modificarTitulo();
                    break;
                case 4:
                    prestarItem();
                    break;
                case 5:
                    devolverItem();
                    break;
            }

        } while (opcion != 0);
    }

    private void mostrarCatalogo() {
        for (ItemBiblioteca item : catalogo) {
            System.out.println(item);
        }
    }

    private void añadirItem() {

        System.out.print("Tipo (1=Libro, 2=Revista, 3=DVD): ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Título: ");
        String titulo = sc.nextLine();

        switch (tipo) {
            case 1:
                System.out.print("Autor: ");
                String autor = sc.nextLine();
                catalogo.add(new Libro(id, titulo, autor));
                break;

            case 2:
                System.out.print("Número edición: ");
                int edicion = sc.nextInt();
                sc.nextLine();
                catalogo.add(new Revista(id, titulo, edicion));
                break;

            case 3:
                System.out.print("Director: ");
                String director = sc.nextLine();
                catalogo.add(new DVD(id, titulo, director));
                break;
        }
    }

    private ItemBiblioteca buscarPorId(String id) {

        for (ItemBiblioteca item : catalogo) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    private void modificarTitulo() {

        System.out.print("ID: ");
        String id = sc.nextLine();

        ItemBiblioteca item = buscarPorId(id);

        if (item != null) {
            System.out.print("Nuevo título: ");
            item.setTitulo(sc.nextLine());
        } else {
            System.out.println("No encontrado.");
        }
    }

    private void prestarItem() {

        System.out.print("ID: ");
        String id = sc.nextLine();

        ItemBiblioteca item = buscarPorId(id);

        if (item != null && !item.isEstadoPrestado()) {
            item.prestar();
            System.out.println("Prestado. Días máximos: " + item.getDiasMaximosPrestamo());
        } else {
            System.out.println("No disponible.");
        }
    }

    private void devolverItem() {

        System.out.print("ID: ");
        String id = sc.nextLine();

        ItemBiblioteca item = buscarPorId(id);

        if (item != null && item.isEstadoPrestado()) {

            item.devolver();

            System.out.print("Días de retraso: ");
            int dias = sc.nextInt();

            if (dias > 0) {
                double multa = item.calcularMulta(dias);
                System.out.println("Multa: " + multa + "€");
            }

        } else {
            System.out.println("No estaba prestado.");
        }
    }
}