/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package govtask.core;

import java.io.Serializable; // Necesario para guardar objetos en archivos binarios (.dat)

/**
 * * Clase modelo que representa una Tarea dentro del sistema GovTask-CORE.
 * * TEMA DE CLASE (Programación II - Ing. Oscar Andrade):
 * - Definición de Clases y Objetos: Estructura base (plantilla) para instanciar
 *   entidades del mundo real con sus propias características y comportamientos.
 * 
 * @author wweer
 */
public class Tarea implements Serializable{
    
    // =========================================================================
    // TEMA DE CLASE: Control de Versiones de Serialización (serialVersionUID)
    // Garantiza la compatibilidad entre la clase y los objetos guardados en el archivo.
    // =========================================================================
    private static final long serialversionUID = 1L;
    
    // =========================================================================
    // TEMA DE CLASE: Encapsulamiento y Modificadores de Acceso
    // Se declaran los atributos como 'private' para proteger la integridad de 
    // los datos y evitar modificaciones directas desde fuera de la clase.
    // =========================================================================
    private String id;
    private String nombreTarea;
    private String colaborador;
    private String area;
    private String estado;
    
    // =========================================================================
    // TEMA DE CLASE: Constructores y Sobrecarga de Constructores
    // Permite inicializar objetos de diferentes maneras según la necesidad:
    // vacío (por defecto) o pasando todos los valores iniciales.
    // =========================================================================
    
    /**
     * Constructor vacío: Inicializa una instancia de Tarea con valores por defecto.
     */
    public Tarea() {
    }
    
    /**
     * Constructor parametrizado: Inicializa una instancia asignando valores
     * mediante la palabra reservada 'this' para diferenciar atributos de parámetros.
     */
    public Tarea(String id, String nombreTarea, String colaborador, String area, String estado) {
        this.id = id;
        this.nombreTarea = nombreTarea;
        this.colaborador = colaborador;
        this.area = area;
        this.estado = estado;
    }
    
    // =========================================================================
    // TEMA DE CLASE: Métodos de Acceso (Getters y Setters)
    // Interfaces públicas ('public') que permiten leer (get) y modificar (set) 
    // de manera controlada los atributos privados de la clase.
    // =========================================================================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public String getColaborador() {
        return colaborador;
    }

    public void setColaborador(String colaborador) {
        this.colaborador = colaborador;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    // =========================================================================
    // TEMA DE CLASE: Polimorfismo y Sobrescritura de Métodos (@Override)
    // Se redefine el método heredado de la clase padre 'Object' para devolver
    // una cadena de texto legible con el estado actual del objeto.
    // =========================================================================
    @Override
    public String toString() {
        return "Tarea{" + "id=" + id + ", nombreTarea=" + nombreTarea + ", colaborador=" + colaborador + ", area=" + area + ", estado=" + estado + '}';
    }    
}//FIN DE LA CLASE "TAREA"
