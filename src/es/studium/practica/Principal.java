package es.studium.practica;

import java.io.IOException;
import java.nio.file.Path;

public class Principal {
    public static void main(String[] args) throws IOException {
        Path directorio = Path.of("datos");

        ArticuloAComprar arroz = new ArticuloAComprar("Paquete de arroz de 1 Kg", 3, "Kg");
        ArticuloAComprar leche = new ArticuloAComprar("Leche entera", 2, "L");
        ArticuloAComprar pan = new ArticuloAComprar("Barra de pan", 2, "U");
        ArticuloAComprar manzanas = new ArticuloAComprar("Manzanas", 1, "Kg");
        ArticuloAComprar huevos = new ArticuloAComprar("Huevos", 12, "U");

        ListaDeLaCompra mercadona = new ListaDeLaCompra("Mercadona");
        mercadona.agregarProductoAComprar(arroz);
        mercadona.agregarProductoAComprar(leche);
        mercadona.agregarProductoAComprar(pan);
        mercadona.agregarProductoAComprar(manzanas);
        mercadona.agregarProductoAComprar(huevos);

        ListaDeLaCompra mercadoBarrio = new ListaDeLaCompra();
        mercadoBarrio.setNombreLista("MercadoBarrio");
        mercadoBarrio.agregarProductoAComprar(pan);
        mercadoBarrio.agregarProductoAComprar(manzanas);

        System.out.println("Lista antes de eliminar un artículo:");
        mostrar(mercadona);

        Path archivo = PersistenciaListaCompra.guardar(mercadona, directorio);
        ListaDeLaCompra recuperada = PersistenciaListaCompra.cargar(archivo);
        recuperada.eliminarArticulo("Leche entera");

        System.out.println("\nLista recuperada después de eliminar \"Leche entera\":");
        mostrar(recuperada);
        System.out.println("\nSegunda lista: " + mercadoBarrio.getNombreLista()
                + " (" + mercadoBarrio.getArticulos().size() + " artículos)");
        System.out.println("Archivo creado: " + archivo);
    }

    private static void mostrar(ListaDeLaCompra lista) {
        System.out.println("[" + lista.getNombreLista() + "]");
        for (ArticuloAComprar articulo : lista.getArticulos()) {
            System.out.println("- " + articulo);
        }
    }
}
