package inventario.service;

import inventario.model.Producto;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Servicio que gestiona el inventario usando únicamente ficheros de texto.
 * Formato del fichero de inventario:
 *
 *   # id_externo;nombre;precio;stock;categoria
 *   1;Bolígrafo azul;0.80;100;Papelería
 *   2;Cuaderno rayado;2.50;50;Papelería
 */
public class FileInventoryService {

    private final String ficheroInventario;
    private final String ficheroRegistro;

    // Lista en memoria de productos
    private final List<Producto> productos = new ArrayList<>();

    public FileInventoryService(String ficheroInventario, String ficheroRegistro) {
        this.ficheroInventario = ficheroInventario;
        this.ficheroRegistro = ficheroRegistro;
    }

    /** Devuelve la lista de productos (la que usa el menú). */
    public List<Producto> getProductos() {
        return productos;
    }

    /** Carga el inventario desde el fichero de texto (si existe). */
    public void cargarDesdeFichero() throws Exception {
        File f = new File(ficheroInventario);
        if (!f.exists()) {
            return; // inventario vacío
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                // id_externo;nombre;precio;stock;categoria
                String[] t = line.split(";", -1);
                if (t.length < 5) continue;

                int idExterno = Integer.parseInt(t[0].trim());
                String nombre = t[1].trim();
                double precio = Double.parseDouble(t[2].trim().replace(",", "."));
                int stock = Integer.parseInt(t[3].trim());
                String categoria = t[4].trim().isEmpty() ? null : t[4].trim();

                Producto p = new Producto(idExterno, nombre, precio, stock, null);
                p.setCategoria(categoria);
                productos.add(p);
            }
        }
    }

    /** Guarda el inventario actual al fichero de texto. */
    public void guardarEnFichero() throws Exception {
        File f = new File(ficheroInventario);
        if (f.getParentFile() != null) {
            f.getParentFile().mkdirs();
        }

        try (PrintWriter pw = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {

            pw.println("# id_externo;nombre;precio;stock;categoria");
            for (Producto p : productos) {
                String categoria = p.getCategoria() == null ? "" : p.getCategoria();
                pw.printf("%d;%s;%.2f;%d;%s%n",
                        p.getIdExterno(),
                        p.getNombre(),
                        p.getPrecio(),
                        p.getStock(),
                        categoria);
            }
        }
    }

    /** Añade un producto nuevo o actualiza si ya existe ese id_externo. */
    public void anadirProducto(Producto nuevo) {
        for (Producto p : productos) {
            if (Objects.equals(p.getIdExterno(), nuevo.getIdExterno())) {
                // Actualizar datos
                p.setNombre(nuevo.getNombre());
                p.setPrecio(nuevo.getPrecio());
                p.setStock(nuevo.getStock());
                p.setCategoria(nuevo.getCategoria());
                return;
            }
        }
        productos.add(nuevo);
    }

    private Producto buscarPorIdExterno(int idExterno) {
        for (Producto p : productos) {
            if (Objects.equals(p.getIdExterno(), idExterno)) return p;
        }
        return null;
    }

    public void registrarEntrada(int idExterno, int cantidad) throws Exception {
        registrarMovimiento(idExterno, cantidad, "ENTRADA");
    }

    public void registrarSalida(int idExterno, int cantidad) throws Exception {
        registrarMovimiento(idExterno, cantidad, "SALIDA");
    }

    /** Actualiza stock y escribe el movimiento en el fichero de registro. */
    private void registrarMovimiento(int idExterno, int cantidad, String tipo) throws Exception {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser > 0");
        }

        Producto p = buscarPorIdExterno(idExterno);
        if (p == null) {
            throw new IllegalArgumentException("No existe producto con id_externo=" + idExterno);
        }

        int stockAnterior = p.getStock();
        int stockNuevo = tipo.equals("ENTRADA")
                ? stockAnterior + cantidad
                : stockAnterior - cantidad;

        if (stockNuevo < 0) {
            throw new IllegalArgumentException("No hay stock suficiente para la salida.");
        }

        p.setStock(stockNuevo);

        // Guardar en fichero de registro
        File f = new File(ficheroRegistro);
        if (f.getParentFile() != null) {
            f.getParentFile().mkdirs();
        }

        try (PrintWriter pw = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(f, true), StandardCharsets.UTF_8))) {

            String fecha = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // Formato: fecha;tipo;id_externo;cantidad;stock_resultante
            pw.printf("%s;%s;%d;%d;%d%n",
                    fecha, tipo, idExterno, cantidad, stockNuevo);
        }
    }

    /** Muestra por consola el contenido del fichero de registro de movimientos. */
    public void mostrarRegistro() throws Exception {
        File f = new File(ficheroRegistro);
        if (!f.exists()) {
            System.out.println("No hay movimientos registrados todavía.");
            return;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {

            System.out.println("\n--- Registro de movimientos ---");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
