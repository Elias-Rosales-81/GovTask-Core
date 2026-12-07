/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package govtask.core;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;


/**
 * Clase gestora central encargada de la lógica de negocio, control por roles
 * y persistencia mediante serialización binaria de las tareas en GovTask-CORE.
 * 
 * TEMA DE CLASE (Programación II - Ing. Oscar Andrade):
 * - Colecciones Dinámicas (ArrayList): Administración de objetos Tarea en RAM.
 * - Serialización de Archivos Binarios: Uso de ObjectOutputStream y 
 *   ObjectInputStream para guardar y recuperar el estado de los objetos en disco
 *   evitando que el archivo sea legible como texto plano.
 * - Manejo de Excepciones (try-catch): Control de errores de entrada/salida (IOException)
 *   y conversión de clases (ClassNotFoundException).
 *
 * @author elias.rosales
 */
public class GestorTareas {
    
    // =========================================================================
    // TEMA DE CLASE: Constantes y Colecciones
    // Nombre del archivo binario donde se serializará la lista de tareas
    // (se guarda por defecto en la carpeta raíz del proyecto).
    // =========================================================================
    private static final String ARCHIVO_TAREAS = "tareas.dat";
    private ArrayList<Tarea> listaTareas;
    
    /**
     * Constructor: Inicializa la colección e intenta cargar automáticamente
     * las tareas almacenadas previamente en el archivo binario.
     */
    public GestorTareas() {
        listaTareas = new ArrayList<>();
        cargarTareas(); // Carga automática al iniciar el gestor
    }
    
    // =========================================================================
    // FASE 2: MÉTODOS OPERATIVOS PARA ROL DE JEFE (CRUD COMPLETO)
    // =========================================================================

    /**
     * Agrega una nueva tarea a la lista en memoria y guarda los cambios en disco.
     */
    public void agregarTarea(Tarea nuevaTarea) {
        listaTareas.add(nuevaTarea);
        guardarTareas();
    }
    
    /**
     * Edita una tarea existente buscando por su ID.
     */
    public boolean editarTarea(String id, String nuevoNombre, String nuevoColab, String nuevaArea, String nuevoEstado) {
        for (Tarea t : listaTareas) {
            if (t.getId().equals(id)) {
                t.setNombreTarea(nuevoNombre);
                t.setColaborador(nuevoColab);
                t.setArea(nuevaArea);
                t.setEstado(nuevoEstado);
                guardarTareas();
                return true;
            }
        }
        return false;
    }
    
    /**
     * Elimina una tarea de la colección según su ID y actualiza el archivo.
     */
    public boolean eliminarTarea(String id) {
        for (int i = 0; i < listaTareas.size(); i++) {
            if (listaTareas.get(i).getId().equals(id)) {
                listaTareas.remove(i);
                guardarTareas();
                return true;
            }
        }
        return false;
    }
    
    /**
     * Retorna todas las tareas registradas (Vista global para el Jefe).
     */
    public ArrayList<Tarea> obtenerTodasLasTareas() {
        return listaTareas;
    }
    
    // =========================================================================
    // FASE 3: MÉTODOS OPERATIVOS PARA ROL DE SUBALTERNO Y FILTROS
    // =========================================================================

    /**
     * Filtra y devuelve únicamente las tareas asignadas a un colaborador específico.
     * 
     * TEMA DE CLASE: Recorrido de colecciones con bucle for-each y filtrado lógico.
     */
    public ArrayList<Tarea> obtenerTareasPorColaborador(String nombreColaborador) {
        ArrayList<Tarea> tareasAsignadas = new ArrayList<>();
        for (Tarea t : listaTareas) {
            if (t.getColaborador().equalsIgnoreCase(nombreColaborador)) {
                tareasAsignadas.add(t);
            }
        }
        return tareasAsignadas;
    }
    
    /**
     * Permite a un subalterno actualizar únicamente el estado de su tarea.
     */
    public boolean actualizarEstadoTarea(String idTarea, String nuevoEstado) {
        for (Tarea t : listaTareas) {
            if (t.getId().equals(idTarea)) {
                t.setEstado(nuevoEstado);
                guardarTareas();
                return true;
            }
        }
        return false;
    }
    
    /**
     * Filtra tareas por área institucional (útil para reportes del Jefe).
     */
    public ArrayList<Tarea> obtenerTareasPorArea(String area) {
        ArrayList<Tarea> tareasArea = new ArrayList<>();
        for (Tarea t : listaTareas) {
            if (t.getArea().equalsIgnoreCase(area)) {
                tareasArea.add(t);
            }
        }
        return tareasArea;
    }
    
    // Filtra tareas por estado(filtracion para visualizar unicamente las tareas con dicho estado)
    public ArrayList<Tarea> obtenerTareasPorEstado(String estado) {
        ArrayList<Tarea> tareasEstado = new ArrayList<>();
        for (Tarea t : listaTareas) {
            if (t.getArea().equalsIgnoreCase(estado)) {
                tareasEstado.add(t);
            }
        }
        return tareasEstado;
    }
    
    // =========================================================================
    // FASE 4: PERSISTENCIA Y SERIALIZACIÓN DE ARCHIVOS BINARIOS (.dat)
    // =========================================================================

    /**
     * Serializa la lista completa de tareas hacia un archivo binario en disco.
     * 
     * TEMA DE CLASE: Flujos de salida de objetos (FileOutputStream y ObjectOutputStream).
     * Convierte los objetos en bytes para proteger el contenido contra lectura directa.
     */
    public void guardarTareas() {
        try (FileOutputStream fos = new FileOutputStream(ARCHIVO_TAREAS);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(listaTareas);
            
        } catch (IOException e) {
            System.err.println("Error al serializar y guardar las tareas: " + e.getMessage());
        }
    }
    
    /**
     * Deserializa y recupera la lista de tareas desde el archivo binario en disco.
     * 
     * TEMA DE CLASE: Flujos de entrada de objetos (FileInputStream y ObjectInputStream)
     * y conversión explícita de tipos (Casting).
     */
    @SuppressWarnings("unchecked")
    public void cargarTareas() {
        File archivo = new File(ARCHIVO_TAREAS);
        
        // Si el archivo aún no existe (primera ejecución), no intenta leerlo
        if (!archivo.exists()) {
            return;
        }

        try (FileInputStream fis = new FileInputStream(archivo);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            // Se reconstruye el ArrayList desde los bytes almacenados
            listaTareas = (ArrayList<Tarea>) ois.readObject();
            
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al deserializar y cargar las tareas: " + e.getMessage());
        }
    }    
}//FIN CLASS GestorTareas
