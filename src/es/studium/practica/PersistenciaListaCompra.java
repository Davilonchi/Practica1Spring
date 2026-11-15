package es.studium.practica;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Guarda las listas como texto UTF-8. Cada artículo ocupa una línea y sus
 * campos están separados por '|', con escape para conservar cualquier texto.
 */
public final class PersistenciaListaCompra {
    private PersistenciaListaCompra() {
    }

    public static Path guardar(ListaDeLaCompra lista, Path directorio) throws IOException {
        if (lista == null || lista.getNombreLista() == null
                || lista.getNombreLista().isBlank()) {
            throw new IllegalArgumentException("La lista debe tener un nombre");
        }
        Files.createDirectories(directorio);
        Path archivo = directorio.resolve(lista.getNombreLista() + ".txt");
        List<String> lineas = new ArrayList<>();
        lineas.add("# Lista de la compra: " + escapar(lista.getNombreLista()));
        for (ArticuloAComprar articulo : lista.getArticulos()) {
            lineas.add(escapar(articulo.getDescripcion()) + "|"
                    + articulo.getCantidad() + "|"
                    + escapar(articulo.getUnidad()));
        }
        Files.write(archivo, lineas, StandardCharsets.UTF_8);
        return archivo;
    }

    public static ListaDeLaCompra cargar(Path archivo) throws IOException {
        List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
        String nombre = archivo.getFileName().toString();
        if (nombre.endsWith(".txt")) {
            nombre = nombre.substring(0, nombre.length() - 4);
        }
        ListaDeLaCompra lista = new ListaDeLaCompra(nombre);

        for (String linea : lineas) {
            if (linea.isBlank() || linea.startsWith("#")) {
                continue;
            }
            List<String> campos = separarCampos(linea);
            if (campos.size() != 3) {
                throw new IOException("Formato incorrecto en el archivo: " + linea);
            }
            try {
                lista.agregarProductoAComprar(new ArticuloAComprar(
                        desescapar(campos.get(0)),
                        Integer.parseInt(campos.get(1)),
                        desescapar(campos.get(2))));
            } catch (NumberFormatException exception) {
                throw new IOException("Cantidad incorrecta en el archivo: " + linea, exception);
            }
        }
        return lista;
    }

    private static List<String> separarCampos(String linea) {
        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean escapado = false;
        for (char caracter : linea.toCharArray()) {
            if (escapado) {
                campo.append('\\').append(caracter);
                escapado = false;
            } else if (caracter == '\\') {
                escapado = true;
            } else if (caracter == '|') {
                campos.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(caracter);
            }
        }
        if (escapado) {
            campo.append('\\');
        }
        campos.add(campo.toString());
        return campos;
    }

    private static String escapar(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace("\\", "\\\\")
                .replace("|", "\\|")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    private static String desescapar(String valor) {
        StringBuilder resultado = new StringBuilder();
        boolean escapado = false;
        for (char caracter : valor.toCharArray()) {
            if (escapado) {
                resultado.append(caracter == 'n' ? '\n' : caracter == 'r' ? '\r' : caracter);
                escapado = false;
            } else if (caracter == '\\') {
                escapado = true;
            } else {
                resultado.append(caracter);
            }
        }
        if (escapado) {
            resultado.append('\\');
        }
        return resultado.toString();
    }
}
