package co.edu.sena.semana01;

public class ServicioZapateria {
    // Atributos (5 mínimo)
    private String nombreServicio;
    private String empleado;
    private int capacidadCalzado;
    private double duracionHoras;
    private boolean activo;
    
    // Constructor
    public ServicioZapateria(String nombreServicio, String empleado, int capacidadCalzado, double duracionHoras, boolean activo) {
        this.nombreServicio = nombreServicio;
        this.empleado = empleado;
        this.capacidadCalzado = capacidadCalzado;
        this.duracionHoras = duracionHoras;
        this.activo = activo;
    }
    
    // Método void (imprime información)
    public void showInfo() {
        System.out.println("=== SERVICIO DE ZAPATERÍA ===");
        System.out.println("Servicio: " + nombreServicio);
        System.out.println("Empleado: " + empleado);
        System.out.println("Capacidad: " + capacidadCalzado + " pares de zapatos");
        System.out.println("Duración: " + duracionHoras + " horas");
        System.out.println("Estado: " + (activo ? "DISPONIBLE" : "NO DISPONIBLE"));
    }
    
    // Método que retorna valor calculado
    public double calcularCostoTotal() {
        double costoPorPar = 8000; // Costo base por par de zapatos
        double costoTotal = capacidadCalzado * costoPorPar;
        
        // Ajuste de precio según duración del servicio
        if (duracionHoras > 3) {
            costoTotal *= 1.5; // Servicios más largos cuestan 50% más
        }
        
        return costoTotal;
    }
    
    // Getter
    public String getNombreServicio() {
        return nombreServicio;
    }
    
    // Setter
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}