/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package govtask.core;

import java.io.Serializable; // Importación para permitir serialización si se requiere persistencia

/**
 * Clase modelo que representa a un Usuario dentro del sistema GovTask-CORE.
 * 
 * TEMA DE CLASE (Programación II - Ing. Oscar Andrade):
 * - Definición de Clases y Objetos: Estructura base para autenticación y roles.
 * - Encapsulamiento: Atributos privados y métodos de acceso controlados.
 * 
 * @author Elias Rosales
 */
public class Usuario implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Atributos privados (Encapsulamiento)
    private String usuario;
    private String password;
    private String nombreCompleto;
    private String area;
    private String rol; // "JEFE" o "SUBALTERNO"

    /**
     * Constructor vacío por defecto.
     */
    public Usuario() {
    }

    /**
     * Constructor parametrizado para inicializar credenciales y rol.
     */
    public Usuario(String usuario, String password, String nombreCompleto, String area, String rol) {
        this.usuario = usuario;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.area = area;
        this.rol = rol;
    }

    // Métodos Getters y Setters
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Usuario{usuario=" + usuario + ", nombreCompleto=" + nombreCompleto + ", rol=" + rol + "}";
    }
}//FIN DE LA CLASE USUARIO