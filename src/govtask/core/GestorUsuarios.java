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
 * Clase gestora encargada de administrar los usuarios y validar el acceso al sistema.
 * 
 * TEMA DE CLASE (Programación II - Ing. Oscar Andrade):
 * - Uso de Colecciones (ArrayList): Almacenamiento dinámico de usuarios.
 * - Estructuras de Control: Validación de credenciales mediante bucles y condicionales.
 * 
 * @author Elias Rosales
 */
public class GestorUsuarios {
    
    private ArrayList<Usuario> listaUsuarios;
    private static final String ARCHIVO_USUARIOS = "usuarios.dat";
            
    public GestorUsuarios() {
        listaUsuarios = new ArrayList<>();
        cargarUsuariosPrueba();
        cargarUsuarios();
    }

    private void cargarUsuariosPrueba() {
        // Usuarios iniciales para simular roles en GovTask-CORE
        listaUsuarios.add(new Usuario("jefe.area", "1234", "Elias Rosales", "Tecnología e Informática", "JEFE"));
        listaUsuarios.add(new Usuario("sub.tec", "1234", "Joel de la O", "Soporte Técnico", "SUBALTERNO"));
    }

    /**
     * Valida las credenciales comparando usuario y contraseña.
     */
    public Usuario validarCredenciales(String username, String password) {
        for (Usuario u : listaUsuarios) {
            // Se usa getUsuario() para emparejar con el atributo de la clase Usuario
            if (u.getUsuario().equals(username) && u.getPassword().equals(password)) {
                return u; 
            }
        }
        return null; 
    }

    public void registrarUsuario(Usuario nuevoUsuario) {
        listaUsuarios.add(nuevoUsuario);
    }

    public ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }
    
    public void guardarUsuarios() {
        try (FileOutputStream fos = new FileOutputStream(ARCHIVO_USUARIOS);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(listaUsuarios);
            
        } catch (IOException e) {
            System.err.println("Error al serializar y guardar los usuarios: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    public void cargarUsuarios() {
        File archivo = new File(ARCHIVO_USUARIOS);
        
        // Si el archivo aún no existe (primera ejecución), no intenta leerlo
        if (!archivo.exists()) {
            return;
        }

        try (FileInputStream fis = new FileInputStream(archivo);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            // Se reconstruye el ArrayList desde los bytes almacenados
            listaUsuarios = (ArrayList<Usuario>) ois.readObject();
            
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al deserializar y cargar los usuarios: " + e.getMessage());
        }
    }    
}//FIN DE LA CLASE GESTOR_USUARIOS
