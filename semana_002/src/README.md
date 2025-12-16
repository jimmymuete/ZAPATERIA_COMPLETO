# Semana 02 - Fundamentos de Clases y Objetos

## 📝 Descripción
En esta semana se crean dos clases de la Zapatería "Paso Firme" con sus respectivos objetos, para corroborar que la estructura de las clases creadas sea correcta. Estas clases están relacionadas entre sí, además se crea una clase gestora.

## 🎯 Objetivos Cumplidos
1. ✅ Comprender qué es una clase y un objeto en profundidad
2. ✅ Definir atributos (estado) y métodos (comportamiento) en una clase
3. ✅ Instanciar objetos a partir de una clase
4. ✅ Aplicar encapsulación básica usando modificadores de acceso
5. ✅ Modelar objetos del mundo real en código Java

## 📂 Archivos Entregados
* `src/Empleado.java` - Clase de la Zapatería "Paso Firme"
* `src/AreaServicio.java` - Clase relacionada con la clase Empleado
* `src/PasoFirme.java` - Clase gestora de la Zapatería
* `src/Main.java` - Programa de demostración

## 📊 Contexto del Dominio
Paso Firme es una zapatería que ofrece servicios de venta de calzado, reparación, mantenimiento y personalización de zapatos. Cuenta con 8 empleados y atiende aproximadamente 100 clientes semanales.

## 🔗 Relaciones entre Clases
* Empleado ↔ AreaServicio: Un empleado está asignado a un área de servicio específica
* PasoFirme gestiona múltiples AreaServicio: La clase gestora administra todas las áreas de la zapatería mediante un ArrayList