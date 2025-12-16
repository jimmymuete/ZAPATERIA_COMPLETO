package co.edu.sena.semana04;

public class Empleado extends Persona {
    private String especialidad;
    private String horario;
    
    public Empleado(String nombre, String direccion, String email, int identificacion, int edad, String especialidad, String horario) {
        super(nombre, direccion, email, identificacion, edad); // Llamada al constructor de Persona
        this.especialidad = especialidad;
        this.horario = horario;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("=== EMPLEADO ===");
        super.mostrarInformacion();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Horario: " + horario);
    }
    
    @Override
    public void inscribirEnServicio(String servicio) {
        System.out.println(nombre + " (Empleado) ha sido asignado para operar el servicio: " + servicio);
    }
    
    // Getters
    public String getEspecialidad() {
        return especialidad;
    }
    
    public String getHorario() {
        return horario;
    }
    
    // Setters
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public void setHorario(String horario) {
        this.horario = horario;
    }
}