package co.edu.sena.semana03;

public class ImproveEmpleado {
    // Atributos privados
    private String nombreEmpleado;
    private int idEmpleado;
    private String direccion;
    private int celular;
    private String tipoServicio;
    private int horaEntrada;
    private int horaSalida;
    private int numeroServiciosDia;

    // Constructor por defecto
    public ImproveEmpleado() {
        this.nombreEmpleado = "Desconocido";
        this.idEmpleado = 0;
        this.direccion = "No especificada";
        this.celular = 0;
        this.tipoServicio = "Sin servicio asignado";
        this.horaEntrada = 8; // Por defecto entrada a las 8 AM
        this.horaSalida = 17; // Por defecto salida a las 5 PM
        this.numeroServiciosDia = 0;
    }

    // Constructor con parámetros
    public ImproveEmpleado(String nombre, int id, String direccion, int celular, String tipoServicio, int horaEntrada, int horaSalida, int numeroServiciosDia) {
        setNombreEmpleado(nombre);
        setIdEmpleado(id);
        setDireccion(direccion);
        setCelular(celular);
        setTipoServicio(tipoServicio);
        setHoraEntrada(horaEntrada);
        setHoraSalida(horaSalida);
        setNumeroServiciosDia(numeroServiciosDia);
    }

    // Método toString para mostrar el nombre del empleado de forma sencilla
    @Override
    public String toString() {
        return "Empleado: " + nombreEmpleado;
    }

    // Método para mostrar la información completa del empleado
    public void showInfo() {
        System.out.println("Empleado: " + getNombreEmpleado());
        System.out.println("Identificación: " + getIdEmpleado());
        System.out.println("Dirección: " + getDireccion());
        System.out.println("Celular: " + getCelular());
        System.out.println("Servicio asignado: " + getTipoServicio());
        System.out.println("Hora de entrada: " + getHoraEntrada() + ":00");
        System.out.println("Hora de salida: " + getHoraSalida() + ":00");
        System.out.println("Número de servicios al día: " + getNumeroServiciosDia());
    }

    // Método que retorna valor calculado: Horas trabajadas
    public double calcularHorasTrabajadas() {
        if (horaSalida < horaEntrada) {
            System.out.println("Error: La hora de salida no puede ser anterior a la de entrada.");
            return 0; // Si la hora de salida es menor a la de entrada, devolver 0
        }
        return horaSalida - horaEntrada; // Máximo 8h diarias
    }

    // Métodos Getter
    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public String getDireccion() {
        return direccion;
    }

    public int getCelular() {
        return celular;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public int getHoraEntrada() {
        return horaEntrada;
    }

    public int getHoraSalida() {
        return horaSalida;
    }

    public int getNumeroServiciosDia() {
        return numeroServiciosDia;
    }

    // Métodos Setter con validaciones
    public void setNombreEmpleado(String nombreEmpleado) {
        if (nombreEmpleado != null && !nombreEmpleado.trim().isEmpty()) {
            this.nombreEmpleado = nombreEmpleado;
        } else {
            System.out.println("Error: El nombre del empleado no puede ser vacío.");
        }
    }

    public void setIdEmpleado(int idEmpleado) {
        if (idEmpleado > 0) {
            this.idEmpleado = idEmpleado;
        } else {
            System.out.println("Error: La identificación del empleado debe ser mayor que 0.");
        }
    }

    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.trim().isEmpty()) {
            this.direccion = direccion;
        } else {
            System.out.println("Error: La dirección no puede ser vacía.");
        }
    }

    public void setCelular(int celular) {
        if (celular > 0) {
            this.celular = celular;
        } else {
            System.out.println("Error: El número de celular no puede ser negativo o cero.");
        }
    }

    public void setTipoServicio(String tipoServicio) {
        if (tipoServicio != null && !tipoServicio.trim().isEmpty()) {
            this.tipoServicio = tipoServicio;
        } else {
            System.out.println("Error: El tipo de servicio no puede ser vacío.");
        }
    }

    public void setHoraEntrada(int horaEntrada) {
        if (horaEntrada >= 0 && horaEntrada <= 24) { // Validación de hora de entrada
            this.horaEntrada = horaEntrada;
        } else {
            System.out.println("Error: La hora de entrada debe estar entre 0 y 24.");
        }
    }

    public void setHoraSalida(int horaSalida) {
        if (horaSalida >= 0 && horaSalida <= 24) { // Validación de hora de salida
            this.horaSalida = horaSalida;
        } else {
            System.out.println("Error: La hora de salida debe estar entre 0 y 24.");
        }
    }

    public void setNumeroServiciosDia(int numeroServiciosDia) {
        if (numeroServiciosDia >= 0) {
            this.numeroServiciosDia = numeroServiciosDia;
        } else {
            System.out.println("Error: El número de servicios no puede ser negativo.");
        }
    }
}