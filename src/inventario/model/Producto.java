package inventario.model;

/**
 * Modelo de producto. 
 */
public class Producto {

    private Integer id;          // id interno 
    private Integer idExterno;   // id que se usa también en ficheros
    private String  nombre;
    private Double  precio;
    private Integer stock;
    private Integer idCategoria; // usado en la parte BD
    private String  categoria;   // nombre de categoría en la parte de ficheros

    public Producto() {
    }

    public Producto(Integer idExterno, String nombre, Double precio, Integer stock, Integer idCategoria) {
        this.idExterno = idExterno;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.idCategoria = idCategoria;
    }

    // Getters y setters básicos

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdExterno() {
        return idExterno;
    }

    public void setIdExterno(Integer idExterno) {
        this.idExterno = idExterno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    // Campo específico para la parte de ficheros
    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
