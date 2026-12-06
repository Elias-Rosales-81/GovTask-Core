package govtask.core;

import java.util.ArrayList;

/**
 * Clase principal de prueba para validar en consola el funcionamiento del 
 * sistema GovTask-CORE (Autenticación por roles y Persistencia de Tareas).
 * 
 * @author Elias Rosales
 */
public class GovTaskCORE {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   INICIANDO PRUEBA DE CONSOLA - GOVTASK-CORE     ");
        System.out.println("==================================================");

        // 1. PRUEBA DE LA FASE 1: GESTIÓN DE USUARIOS Y AUTENTICACIÓN (LOGIN)
        GestorUsuarios gestorUsuarios = new GestorUsuarios();
        
        System.out.println("\n[PRUEBA 1] Probando autenticación de usuarios...");
        
        Usuario u1 = gestorUsuarios.validarCredenciales("jefe.area", "1234");
        
        if (u1 != null) {
            System.out.println("¡Login exitoso! -> Usuario: " + u1.getNombreCompleto() 
                    + " | Área: " + u1.getArea() + " | Rol: " + u1.getRol());
        } else {
            System.out.println("Error: Credenciales incorrectas para el Jefe.");
        }

        // 2. PRUEBA DE LAS FASES 2, 3 Y 4: GESTOR DE TAREAS Y SERIALIZACIÓN
        GestorTareas gestorTareas = new GestorTareas();
        
        System.out.println("\n[PRUEBA 2] Verificando tareas cargadas desde disco (tareas.dat)...");
        ArrayList<Tarea> tareasActuales = gestorTareas.obtenerTodasLasTareas();
        System.out.println("Tareas encontradas actualmente en memoria/disco: " + tareasActuales.size());

        if (tareasActuales.isEmpty()) {
            System.out.println("\n[PRUEBA 3] Agregando una nueva tarea institucional...");
            
            Tarea nuevaTarea = new Tarea(
                "T-001", 
                "Auditoría de Servidores Dell PowerEdge", 
                "Andres Escoto", 
                "Tecnología e Informática", 
                "EN PROCESO"
            );
            
            gestorTareas.agregarTarea(nuevaTarea);
            System.out.println("Tarea agregada y serializada exitosamente en 'tareas.dat':");
            System.out.println(nuevaTarea);
        } else {
            System.out.println("Listado de tareas existentes:");
            for (Tarea t : tareasActuales) {
                System.out.println(" - " + t);
            }
        }

        System.out.println("\n==================================================");
        System.out.println("   PRUEBA FINALIZADA CON ÉXITO                    ");
        System.out.println("==================================================");
    }
}