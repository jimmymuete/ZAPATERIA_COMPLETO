package co.edu.sena.semana01;

public class Cliente {
    // Atributos (5 mínimo)
    private String nombre;
    private String direccion;
    private String email;
    private int identificacion;
    private int edad;
    private int comprasRealizadas;
    private boolean activo;
    
    // Constructor
    public Cliente(String nombre, String direccion, String email, int identificacion, int edad, int comprasRealizadas, boolean activo) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.email = email;
        this.identificacion = identificacion;
        this.edad = edad;
        this.comprasRealizadas = comprasRealizadas;
        this.activo = activo;
    }
    
    // Método void (imprime información)
    public void mostrarInformacion() {
        System.out.println("=== CLIENTE ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Email: " + email);
        System.out.println("Identificación: " + identificacion);
        System.out.println("Edad: " + edad);
        System.out.println("Compras realizadas: " + comprasRealizadas);
        System.out.println("Estado: " + (activo ? "ACTIVO" : "INACTIVO"));
    }
    
    // Método que retorna valor calculado
    public double calcularDescuentoCompra(int comprasRealizadas) {
        double descuento;
        // Descuento para clientes frecuentes (más de 4 compras)
        if (comprasRealizadas > 4) {
            descuento = 0.15; // 15% de descuento
        } else {
            descuento = 0.05; // 5% de descuento regular
        }
        return descuento;
    }
    
    // Getter
    public String getNombre() {
        return nombre;
    }
    
    // Setter
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}