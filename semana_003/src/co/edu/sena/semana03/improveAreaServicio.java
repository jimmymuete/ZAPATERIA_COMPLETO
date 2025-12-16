package co.edu.sena.semana03;

public class ImproveAreaServicio {
    // Atributos privados
    private String nombreArea;
    private int idArea;
    private ImproveEmpleado empleado;
    private int capacidadCalzado;
    private boolean disponibilidad;
    private String equipamiento;
    private int cantidadEquipamiento;

    // Constructor por defecto
    public ImproveAreaServicio() {
        this.nombreArea = "Área desconocida";
        this.idArea = 0;
        this.empleado = new ImproveEmpleado();  // Usamos un empleado por defecto
        this.capacidadCalzado = 0;
        this.disponibilidad = true;
        this.equipamiento = "No especificado";
        this.cantidadEquipamiento = 0;
    }

    // Constructor con parámetros
    public ImproveAreaServicio(String nombreArea, int idArea, ImproveEmpleado empleado, int capacidadCalzado, boolean disponibilidad, String equipamiento, int cantidadEquipamiento) {
        setNombreArea(nombreArea);  // Usamos el setter para validar
        setIdArea(idArea);  // Usamos el setter para validar
        setEmpleado(empleado);  // Usamos el setter para validar
        setCapacidadCalzado(capacidadCalzado);  // Usamos el setter para validar
        setDisponibilidad(disponibilidad);  // Usamos el setter para validar
        setEquipamiento(equipamiento);  // Usamos el setter para validar
        setCantidadEquipamiento(cantidadEquipamiento);  // Usamos el setter para validar
    }

    // Método toString para mostrar información básica del área de servicio
    @Override
    public String toString() {
        return "Área: " + nombreArea + ", Empleado: " + empleado.getNombreEmpleado();
    }

    // Método para mostrar la información completa del área
    public void showInfo() {
        System.out.println("Nombre del área: " + getNombreArea());
        System.out.println("Número de área: " + getIdArea());
        System.out.println("Empleado: " + getEmpleado().getNombreEmpleado());
        System.out.println("Capacidad: " + getCapacidadCalzado() + " pares de zapatos");
        System.out.println("Disponibilidad: " + (isDisponibilidad() ? "Disponible" : "No disponible"));
        System.out.println("Equipamiento: " + getEquipamiento());
        System.out.println("Cantidad de equipamiento: " + getCantidadEquipamiento());
    }

    // Método para obtener la información del área
    public String obtenerInformacion() {
        return getEmpleado().getNombreEmpleado() + ", " + getNombreArea();
    }

    // Métodos Getter
    public String getNombreArea() {
        return nombreArea;
    }

    public int getIdArea() {
        return idArea;
    }

    public ImproveEmpleado getEmpleado() {
        return empleado;
    }

    public int getCapacidadCalzado() {
        return capacidadCalzado;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public String getEquipamiento() {
        return equipamiento;
    }

    public int getCantidadEquipamiento() {
        return cantidadEquipamiento;
    }

    // Métodos Setter con validaciones
    public void setNombreArea(String nombreArea) {
        if (nombreArea != null && !nombreArea.trim().isEmpty()) {
            this.nombreArea = nombreArea;
        } else {
            System.out.println("Error: El nombre del área no puede ser vacío.");
        }
    }

    public void setIdArea(int idArea) {
        if (idArea > 0) {  // Validación para asegurarse de que el ID sea positivo
            this.idArea = idArea;
        } else {
            System.out.println("Error: El número del área debe ser positivo.");
        }
    }

    public void setEmpleado(ImproveEmpleado empleado) {
        if (empleado != null) {
            this.empleado = empleado;
        } else {
            System.out.println("Error: El empleado no puede ser nulo.");
        }
    }

    public void setCapacidadCalzado(int capacidadCalzado) {
        if (capacidadCalzado > 0) {  // Validación para asegurarse de que la capacidad sea positiva
            this.capacidadCalzado = capacidadCalzado;
        } else {
            System.out.println("Error: La capacidad debe ser mayor que 0.");
        }
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public void setEquipamiento(String equipamiento) {
        if (equipamiento != null && !equipamiento.trim().isEmpty()) {
            this.equipamiento = equipamiento;
        } else {
            System.out.println("Error: El equipamiento no puede ser vacío.");
        }
    }

    public void setCantidadEquipamiento(int cantidadEquipamiento) {
        if (cantidadEquipamiento >= 0) {  // Validación para asegurarse de que la cantidad de equipos no sea negativa
            this.cantidadEquipamiento = cantidadEquipamiento;
        } else {
            System.out.println("Error: La cantidad de equipamiento no puede ser negativa.");
        }
    }
}