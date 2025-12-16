package co.edu.sena.semana02;

import java.util.ArrayList;

public class PasoFirme {
    private String nombre;
    private ArrayList<AreaServicio> areasServicio;
    
    public PasoFirme(String nombre) {
        this.nombre = nombre;
        this.areasServicio = new ArrayList<>();
    }
    
    // Agregar un área de servicio
    public void agregarAreaServicio(AreaServicio areaServicio) {
        // Validación de ID duplicado
        for (AreaServicio area : areasServicio) {
            if (area.getIdArea() == areaServicio.getIdArea()) {
                System.out.println("Error: Ya existe un área con la misma ID.");
                return;
            }
        }
        areasServicio.add(areaServicio);
        System.out.println("Área de servicio agregada con éxito.");
    }
    
    // Mostrar información de todas las áreas
    public void mostrarAreasServicio() {
        if (areasServicio.isEmpty()) {
            System.out.println("No hay áreas de servicio registradas.");
        } else {
            for (AreaServicio area : areasServicio) {
                area.showInfo();
            }
        }
    }
    
    // Getter para el nombre
    public String getNombre() {
        return nombre;
    }
}