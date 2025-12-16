package co.edu.sena.semana02;

public class AreaServicio {
    private String nombreArea;
    private int idArea;
    private Empleado empleado;
    private int capacidadCalzado;
    private boolean disponibilidad;
    private String equipamiento;
    private int cantidadEquipamiento;
    
    // Constructor
    public AreaServicio(String nombre, int id, Empleado empleado, int capacidadCalzado, boolean disponibilidad, String equipamiento, int cantidadEquipamiento) {
        this.nombreArea = nombre;
        this.idArea = id;
        this.empleado = empleado;
        this.capacidadCalzado = capacidadCalzado;
        this.disponibilidad = disponibilidad;
        this.equipamiento = equipamiento;
        this.cantidadEquipamiento = cantidadEquipamiento;
    }
    
    public void showInfo() {
        System.out.println("Nombre del área: " + nombreArea);
        System.out.println("Número de área: " + idArea);
        System.out.println("Empleado: " + empleado);
        System.out.println("Capacidad: " + capacidadCalzado + " pares de zapatos");
        System.out.println("Disponibilidad: " + (disponibilidad ? "Disponible" : "No disponible"));
        System.out.println("Equipamiento: " + equipamiento);
        System.out.println("Cantidad de equipamiento: " + cantidadEquipamiento);
    }
    
    // Método de negocio
    public String obtenerInformacion() {
        return nombreArea + ", " + empleado;
    }
    
    // Getters
    public String getEquipamiento() {
        return equipamiento;
    }
    
    public int getIdArea() {
        return idArea;
    }
    
    public boolean isDisponibilidad() {
        return disponibilidad;
    }
    
    // Setters
    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
    
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
}