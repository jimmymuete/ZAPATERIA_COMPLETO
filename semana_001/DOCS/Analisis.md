# Análisis del Dominio: Zapatería "Paso Firme"

## 1. Identificación de Objetos

### Objeto Principal: ServicioZapateria
* **Justificación:** Es una zapatería que ofrece diferentes servicios (venta de calzado, reparación, mantenimiento y personalización de zapatos), por esta razón ServicioZapateria es la clase principal.
* **Atributos identificados:** Tipo de servicio, precio base, tiempo estimado (en horas), empleado asignado, y si el servicio está disponible.
* **Comportamientos:** Los comportamientos iniciales serán calcular el costo total del servicio según el tipo y cantidad de calzado, y mostrar la información del servicio.

### Objeto Secundario: Cliente
* **Justificación:** La clase Cliente es secundaria, ya que cada servicio ofrecido en la zapatería necesita un receptor final que solicite y pague por el servicio.
* **Relación con objeto principal:** Como se explicó anteriormente, se necesitan los clientes que recibirán y pagarán por los servicios de zapatería.

## 2. Diagrama de Clases (opcional)
[Espacio para diagrama]

## 3. Decisiones de Diseño

* **¿Por qué elegí estos atributos?**
   * Porque son fundamentales para la identificación y gestión de los servicios de zapatería y sus clientes.

* **¿Qué validaciones implementé?**
   * Validé las clases creando objetos en la clase Main.java para verificar el correcto funcionamiento de los servicios y la asignación de clientes.

* **¿Qué relaciones identifiqué?**
   * Los clientes solicitan servicios de zapatería.
   * Los clientes se registran en la zapatería.
   * Los servicios de zapatería son pagados por los clientes.
   * Los empleados realizan los servicios de zapatería.