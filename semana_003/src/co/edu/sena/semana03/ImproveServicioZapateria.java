package co.edu.sena.semana03;

public class ImproveServicioZapateria {
    // Atributos privados
    private String nombreServicio;
    private String empleado;
    private int capacidadCalzado;
    private int duracionHoras;
    private boolean activo;
    
    // Constructor por defecto
    public ImproveServicioZapateria() {
        this.nombreServicio = "Servicio desconocido";
        this.empleado = "Empleado desconocido";
        this.capacidadCalzado = 0;
        this.duracionHoras = 1;
        this.activo = false;
    }
    
    // Constructor con parámetros
    public ImproveServicioZapateria(String nombreServicio, String empleado, int capacidadCalzado, int duracionHoras, boolean activo) {
        setNombreServicio(nombreServicio);
        setEmpleado(empleado);
        setCapacidadCalzado(capacidadCalzado);
        setDuracionHoras(duracionHoras);
        setActivo(activo);
    }
    
    // Método para mostrar información
    public void showInfo() {
        System.out.println("Servicio: " + getNombreServicio());
        System.out.println("Empleado: " + getEmpleado());
        System.out.println("Capacidad: " + getCapacidadCalzado() + " pares de zapatos");
        System.out.println("Duración: " + getDuracionHoras() + " horas");
        System.out.println("Estado: " + (isActivo() ? "DISPONIBLE" : "NO DISPONIBLE"));
    }
    
    // Método que retorna valor calculado
    public double calcularCostoTotal() {
        double costoPorPar = 8000; // Costo base por par de zapatos
        double costoTotal = getCapacidadCalzado() * costoPorPar;
        
        // Ajuste de precio según duración del servicio
        if (getDuracionHoras() > 3) {
            costoTotal *= 1.5; // Servicios más largos cuestan 50% más
        }
        
        return costoTotal;
    }
    
    // Métodos Getter
    public String getNombreServicio() {
        return nombreServicio;
    }
    
    public String getEmpleado() {
        return empleado;
    }
    
    public int getCapacidadCalzado() {
        return capacidadCalzado;
    }
    
    public int getDuracionHoras() {
        return duracionHoras;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    // Métodos Setter con validaciones
    public void setNombreServicio(String nombreServicio) {
        if (nombreServicio != null && !nombreServicio.trim().isEmpty()) {
            this.nombreServicio = nombreServicio;
        } else {
            System.out.println("Error: El nombre del servicio no puede ser vacío.");
        }
    }
    
    public void setEmpleado(String empleado) {
        if (empleado != null && !empleado.trim().isEmpty()) {
            this.empleado = empleado;
        } else {
            System.out.println("Error: El nombre del empleado no puede ser vacío.");
        }
    }
    
    public void setCapacidadCalzado(int capacidadCalzado) {
        if (capacidadCalzado > 0) {  // Validación para asegurarse de que la capacidad sea positiva
            this.capacidadCalzado = capacidadCalzado;
        } else {
            System.out.println("Error: La capacidad debe ser mayor que 0.");
        }
    }
    
    public void setDuracionHoras(int duracionHoras) {
        if (duracionHoras > 0) {  // Validación para que la duración del servicio sea positiva
            this.duracionHoras = duracionHoras;
        } else {
            System.out.println("Error: La duración del servicio debe ser mayor a 0 horas.");
        }
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    // Métodos auxiliares privados (se pueden usar para validar o realizar cálculos internos)
    private boolean esEmpleadoValido(String empleado) {
        return empleado != null && !empleado.trim().isEmpty();
    }
}