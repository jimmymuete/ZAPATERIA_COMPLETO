package co.edu.sena.semana04;

public class Cliente extends Persona {
    private int comprasRealizadas;
    private boolean activo;
    
    public Cliente(String nombre, String direccion, String email, int identificacion, int edad, int comprasRealizadas, boolean activo) {
        super(nombre, direccion, email, identificacion, edad); // Llamada al constructor de Persona
        this.comprasRealizadas = comprasRealizadas;
        this.activo = activo;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("=== CLIENTE ===");
        super.mostrarInformacion();
        System.out.println("Compras realizadas: " + comprasRealizadas);
        System.out.println("Estado: " + (activo ? "ACTIVO" : "INACTIVO"));
    }
    
    @Override
    public void inscribirEnServicio(String servicio) {
        System.out.println(nombre + " (Cliente) ha sido inscrito para recibir el servicio: " + servicio);
        this.comprasRealizadas++;
    }
    
    // Método específico de Cliente
    public double calcularDescuentoCompra() {
        double descuento;
        // Descuento para clientes frecuentes
        if (comprasRealizadas > 4) {
            descuento = 0.15; // 15% de descuento
        } else {
            descuento = 0.05; // 5% de descuento regular
        }
        return descuento;
    }
    
    // Getters
    public int getComprasRealizadas() {
        return comprasRealizadas;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    // Setters
    public void setComprasRealizadas(int comprasRealizadas) {
        this.comprasRealizadas = comprasRealizadas;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}