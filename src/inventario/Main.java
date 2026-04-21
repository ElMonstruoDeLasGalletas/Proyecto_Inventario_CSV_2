package inventario;

import inventario.service.FileInventoryService;
import inventario.model.Producto;

import java.util.List;
import java.util.Scanner;

/**
 * Versión del programa que trabaja únicamente con ficheros de texto.
 * No utiliza base de datos: toda la información se guarda en disco.
 */
public class Main {

    // Carpeta de trabajo dentro del proyecto
    private static final String BASE = "src/archivos/";
    private static final String FICHERO_INVENTARIO = BASE + "inventario.txt";
    private static final String FICHERO_REGISTRO   = BASE + "registro.txt";

    public static void main(String[] args) {
        FileInventoryService fs = new FileInventoryService(FICHERO_INVENTARIO, FICHERO_REGISTRO);

        // Cargar datos del fichero (si existe)
        try {
            fs.cargarDesdeFichero();
        } catch (Exception e) {
            System.out.println("No se ha podido cargar el inventario inicial (se empezará vacío).");
        }

        ejecutarMenuFicheros(fs);
    }

    private static void ejecutarMenuFicheros(FileInventoryService fs) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENÚ INVENTARIO (FICHEROS) ===");
            System.out.println("1. Listar productos");
            System.out.println("2. Añadir producto");
            System.out.println("3. Registrar ENTRADA de stock");
            System.out.println("4. Registrar SALIDA de stock");
            System.out.println("5. Guardar inventario en fichero");
            System.out.println("6. Mostrar registro de movimientos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine();

            try {
                switch (op) {
                    case "1":
                        listarProductos(fs);
                        break;
                    case "2":
                        anadirProducto(fs, sc);
                        break;
                    case "3":
                        registrarMovimiento(fs, sc, "ENTRADA");
                        break;
                    case "4":
                        registrarMovimiento(fs, sc, "SALIDA");
                        break;
                    case "5":
                        fs.guardarEnFichero();
                        System.out.println("Inventario guardado en " + FICHERO_INVENTARIO);
                        break;
                    case "6":
                        fs.mostrarRegistro();
                        break;
                    case "0":
                        System.out.println("Guardando y saliendo...");
                        fs.guardarEnFichero();
                        sc.close();
                        return;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void listarProductos(FileInventoryService fs) {
        List<Producto> lista = fs.getProductos();
        if (lista.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
            return;
        }
        System.out.println("\n--- Inventario actual ---");
        for (Producto p : lista) {
            System.out.printf(
                "ID=%d | %s | precio=%.2f | stock=%d | categoria=%s%n",
                p.getIdExterno(),
                p.getNombre(),
                p.getPrecio(),
                p.getStock(),
                p.getCategoria() == null ? "-" : p.getCategoria()
            );
        }
    }

    private static void anadirProducto(FileInventoryService fs, Scanner sc) {
        System.out.println("\n--- Nuevo producto ---");
        System.out.print("id_externo: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("nombre: ");
        String nombre = sc.nextLine();
        System.out.print("precio: ");
        double precio = Double.parseDouble(sc.nextLine());
        System.out.print("stock: ");
        int stock = Integer.parseInt(sc.nextLine());
        System.out.print("categoría (vacío si no aplica): ");
        String cat = sc.nextLine().trim();
        String categoria = cat.isEmpty() ? null : cat;

        Producto p = new Producto(id, nombre, precio, stock, null);
        // Si tu Producto tiene campo String categoria en vez de idCategoria, adapta el constructor/setter
        p.setCategoria(categoria);

        fs.anadirProducto(p);
        System.out.println("Producto añadido al inventario (en memoria).");
    }

    private static void registrarMovimiento(FileInventoryService fs, Scanner sc, String tipo) throws Exception {
        System.out.println("\n--- Registrar " + tipo + " ---");
        System.out.print("id_externo del producto: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("cantidad: ");
        int cantidad = Integer.parseInt(sc.nextLine());

        if (tipo.equals("ENTRADA")) {
            fs.registrarEntrada(id, cantidad);
        } else {
            fs.registrarSalida(id, cantidad);
        }
        System.out.println("Movimiento registrado y anotado en el fichero de registro.");
    }
}
