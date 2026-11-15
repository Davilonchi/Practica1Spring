package es.studium.practica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListaDeLaCompra {
    private String nombreLista;
    private final List<ArticuloAComprar> articulos;

    public ListaDeLaCompra() {
        this("");
    }

    public ListaDeLaCompra(String nombreLista) {
        this.nombreLista = nombreLista;
        this.articulos = new ArrayList<>();
    }

    public String getNombreLista() {
        return nombreLista;
    }

    public void setNombreLista(String nombreLista) {
        this.nombreLista = nombreLista;
    }

    public void agregarProductoAComprar(ArticuloAComprar articulo) {
        if (articulo == null) {
            throw new IllegalArgumentException("El artículo no puede ser null");
        }
        articulos.add(articulo);
    }

    public void eliminarArticulo(String descripcionArticulo) {
        if (descripcionArticulo == null) {
            return;
        }
        articulos.removeIf(articulo -> descripcionArticulo.equals(articulo.getDescripcion()));
    }

    public List<ArticuloAComprar> getArticulos() {
        return Collections.unmodifiableList(articulos);
    }
}
