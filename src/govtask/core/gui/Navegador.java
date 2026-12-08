/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package govtask.core.gui;

import govtask.core.GestorTareas;
import java.awt.CardLayout;
import javax.swing.JPanel;

/**
 *
 * @author joeld
 */
public class Navegador {
    private final CardLayout card = new CardLayout();
    private final JPanel panel = new JPanel(card);
    private GestorTareas gestorTareas = new GestorTareas();
    private boolean hayCambios = false;

    public void agregar(JPanel panel, String nombre) {
        this.panel.add(nombre, panel);
    }
    
    public void mostrar(String nombre) {
        card.show(panel, nombre);
    }
    
    public JPanel getPanel() {
        return this.panel;
    }

    public GestorTareas getGestorTareas() {
        return gestorTareas;
    }
    
    public void marcarCambios() {
        this.hayCambios = true;
    }
    
    public boolean getHayCambios() {
        return this.hayCambios;
    }
}
