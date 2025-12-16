package co.edu.sena.semana02;

public class Empleado {
    private String nombreEmpleado;
    private int idEmpleado;
    private String direccion;
    private int celular;
    private String tipoServicio;
    private int horaEntrada;
    private int horaSalida;
    private int numeroServiciosDia;
    
    // Constructor
    public Empleado(String nombre, int id, String direccion, int celular, String tipoServicio, int horaEntrada, int horaSalida, int numeroServiciosDia) {
        this.nombreEmpleado = nombre;
        this.idEmpleado = id;
        this.direccion = direccion;
        this.celular = celular;
        this.tipoServicio = tipoServicio;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.numeroServiciosDia = numeroServiciosDia;
    }
    
    @Override
    public String toString() {
        return "Empleado: " + nombreEmpleado;
    }
    
    public void showInfo() {
        System.out.println("Empleado: " + nombreEmpleado);
        System.out.println("Identificación: " + idEmpleado);
        System.out.println("Dirección: " + direccion);
        System.out.println("Celular: " + celular);
        System.out.println("Servicio asignado: " + tipoServicio);
        System.out.println("Hora de entrada: " + horaEntrada + ":00");
        System.out.println("Hora de salida: " + horaSalida + ":00");
        System.out.println("Número de servicios al día: " + numeroServiciosDia);
    }
    
    // Método que retorna valor calculado
    public double calcularHorasTrabajadas() {
        return horaSalida - horaEntrada; // máximo 8h diarias
    }
    
    // Getter
    public String getDireccion() {
        return direccion;
    }
    
    // Setter
    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }
}