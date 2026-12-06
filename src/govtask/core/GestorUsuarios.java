/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package govtask.core;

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

    public GestorUsuarios() {
        listaUsuarios = new ArrayList<>();
        cargarUsuariosPrueba();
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
}//FIN DE LA CLASE GESTOR_USUARIOS
