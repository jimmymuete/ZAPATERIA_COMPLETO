package co.edu.sena.semana02;

public class Main {
    public static void main(String[] args) {
        // Crear objetos
        Empleado empleado1 = new Empleado("Daniela Ardila", 1_020_450_033, "CR 3 56 20", 3208504, "Reparación y Mantenimiento", 8, 16, 12);
        
        // Crear relación
        AreaServicio area1 = new AreaServicio("Zona Premium", 01, empleado1, 25, true, "máquinas de coser industriales", 30);
        
        System.out.println("--- EMPLEADOS ---");
        empleado1.showInfo();
        System.out.println("\nTotal Horas: " + empleado1.calcularHorasTrabajadas());
        
        System.out.println("\n--- ÁREAS DE SERVICIO ---");
        area1.showInfo();
        System.out.println("Información: " + area1.obtenerInformacion());
        area1.setEmpleado(empleado1);
        
        // Usar ArrayList
        PasoFirme zapateria = new PasoFirme("Paso Firme");
        zapateria.agregarAreaServicio(area1);
        
        System.out.println("\n--- PASO FIRME ---");
        zapateria.mostrarAreasServicio();
        System.out.println("Información: " + area1.obtenerInformacion());
    }
}