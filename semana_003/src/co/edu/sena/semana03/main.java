package co.edu.sena.semana03;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE CLIENTE ===");
        // Crear un cliente
        ImproveCliente cliente1 = new ImproveCliente("Juan Pérez", "Calle Ficticia 123", "juan@example.com", 12345, 25, 5, true);
        // Mostrar información
        cliente1.mostrarInformacion();
        // Cambiar el estado a inactivo
        cliente1.setActivo(false);
        System.out.println("\n--- Después de cambiar estado ---");
        // Mostrar nuevamente la información
        cliente1.mostrarInformacion();
        // Calcular el descuento
        double descuento = cliente1.calcularDescuentoCompra();
        System.out.println("Descuento aplicable: " + (descuento * 100) + "%");
        
        System.out.println("\n=== PRUEBA DE SERVICIO DE ZAPATERÍA ===");
        ImproveServicioZapateria servicio1 = new ImproveServicioZapateria("Reparación de Tacones", "Daniela Ardila", 25, 3, true);
        servicio1.showInfo();
        System.out.println("Costo total: $" + servicio1.calcularCostoTotal());
        
        // Crear un servicio usando el constructor por defecto
        System.out.println("\n--- Servicio con constructor por defecto ---");
        ImproveServicioZapateria servicio2 = new ImproveServicioZapateria();
        servicio2.showInfo();
        System.out.println("Costo total: $" + servicio2.calcularCostoTotal());
        
        // Modificar el servicio usando los setters
        System.out.println("\n--- Después de modificar con setters ---");
        servicio2.setNombreServicio("Limpieza Premium de Calzado");
        servicio2.setEmpleado("Ana Rodríguez");
        servicio2.setCapacidadCalzado(15);
        servicio2.setDuracionHoras(4);
        servicio2.setActivo(true);
        servicio2.showInfo();
        System.out.println("Costo total: $" + servicio2.calcularCostoTotal());
        
        System.out.println("\n=== PRUEBA DE EMPLEADO ===");
        ImproveEmpleado empleado1 = new ImproveEmpleado("Juan Pérez", 12345, "Calle Ficticia 123", 987654321, "Reparación y Mantenimiento", 8, 16, 12);
        empleado1.showInfo();
        System.out.println("Horas trabajadas: " + empleado1.calcularHorasTrabajadas());
        
        // Crear un empleado usando el constructor por defecto
        System.out.println("\n--- Empleado con constructor por defecto ---");
        ImproveEmpleado empleado2 = new ImproveEmpleado();
        empleado2.showInfo();
        System.out.println("Horas trabajadas: " + empleado2.calcularHorasTrabajadas());
        
        // Modificar los datos usando setters
        System.out.println("\n--- Después de modificar con setters ---");
        empleado2.setNombreEmpleado("Ana Rodríguez");
        empleado2.setHoraEntrada(7);
        empleado2.setHoraSalida(15);
        empleado2.setNumeroServiciosDia(10);
        empleado2.showInfo();
        System.out.println("Horas trabajadas: " + empleado2.calcularHorasTrabajadas());
        
        System.out.println("\n=== PRUEBA DE ÁREA DE SERVICIO ===");
        ImproveAreaServicio area1 = new ImproveAreaServicio("Zona Premium", 101, empleado1, 30, true, "Máquinas de coser industriales", 5);
        area1.showInfo();
        System.out.println("Información del área: " + area1.obtenerInformacion());
        
        // Crear un área de servicio usando el constructor por defecto
        System.out.println("\n--- Área con constructor por defecto ---");
        ImproveAreaServicio area2 = new ImproveAreaServicio();
        area2.showInfo();
        
        // Modificar el área usando setters
        System.out.println("\n--- Después de modificar con setters ---");
        area2.setNombreArea("Zona Estándar");
        area2.setIdArea(102);
        area2.setEmpleado(empleado1);
        area2.setCapacidadCalzado(20);
        area2.setDisponibilidad(true);
        area2.setEquipamiento("Pulidoras de calzado");
        area2.setCantidadEquipamiento(3);
        area2.showInfo();
        System.out.println("Información del área: " + area2.obtenerInformacion());
    }
}