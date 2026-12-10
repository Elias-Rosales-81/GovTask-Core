/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package govtask.core.gui;

import govtask.core.GestorTareas;
import govtask.core.GestorUsuarios;
import govtask.core.Tarea;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author joeld
 */
public class PanelAdmin extends javax.swing.JPanel {
    
    private static Color COLOR_HOVER = new Color(59, 77, 240);
    private static Color FONDO_BOTON_LIMPIAR = new Color(0, 8, 71);
    private static Color FONDO_BOTON_SECUNDARIO = new Color(186, 210, 236);
    private static DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> sorter;
    private Navegador navegador;
    private static GestorTareas gestor;
    /**
     * Creates new form PanelAdmin
     */
    public PanelAdmin(Navegador navPrincipal, GestorTareas gestor) {
        initComponents();
        this.navegador = navPrincipal;
        PanelAdmin.gestor = gestor;
        String[] columnas = {"ID", "Tarea", "Colaborador", "Area", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int columna) {
                return false;
            }
        };
        
        tablaTareas.setModel(modelo);
        
        sorter = new TableRowSorter<>(modelo);
        tablaTareas.setRowSorter(sorter);
        
                
        cmbColab.addActionListener(e -> aplicarFiltros());
        cmbEstado.addActionListener(e -> aplicarFiltros());
        
        txtBuscador.getDocument().addDocumentListener(new DocumentListener(){
            @Override
            public void insertUpdate(DocumentEvent e) {
                aplicarFiltros();
            }
            
            @Override
            public void removeUpdate(DocumentEvent e) {
                aplicarFiltros();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                aplicarFiltros();
            }
        });
        
        
        addComponentListener(new ComponentAdapter(){
            @Override
            public void componentShown(ComponentEvent e) {
                llenarComboColab();
                actualizarTabla();
            }
        });
       
        tablaTareas.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if(!sel) {
                    String s = String.valueOf(v);
                    
                    if(s.equals("COMPLETADA")) {
                        comp.setBackground(new Color(200, 235, 200));
                    } else if(s.equals("EN_PROCESO")) {
                        comp.setBackground(new Color(255, 240, 190));
                    } else if(s.equals("PENDIENTE")) {
                        comp.setBackground(Color.lightGray);
                        
                    }
                    else {
                        comp.setBackground(new Color(250, 210, 210));
                    }
                    comp.setForeground(Color.BLACK);
                }
                
                return comp;
            }
        });
    }
    
    /**
        Inicializa o actualiza segun su llamado de la tabla de tareas.
    */
    public static void actualizarTabla() {
        modelo.setRowCount(0);
        
        for(Tarea t: gestor.obtenerTodasLasTareas()) {
            Object[] tarea = {
                t.getId(),
                t.getNombreTarea(),
                t.getColaborador(),
                t.getArea(),
                t.getEstado()
            };
            modelo.addRow(tarea);
        }
        
    }
    /**
        Este metodo filtra segun la seleccion o escritura que hagamos en
        las distintas opciones que tenemos en la gui para filtrar.
        * <br></br>
        * <br></br>
        * tenemos el comboBox de colaboradores y segun el colaborador seleccionado
        * <br></br>
        el sorter filtrara y mostrara aquellas tareas que coincidan con el colaborador
        seleccionado.
        * <br></br>
        * <br></br>
        * tenemos el comboBox de estados y segun el esatdo seleccionado el sorter
        * <br></br>
        filtrara y mostrara aquellas tareas que coincidan con el estado seleccionado.
        * <br></br>
        * <br></br>
        * tenemos el txtBuscador. tomamos la palabra que se escribe en el textField
        * <br></br>
        y usamos regex para buscar alguna coincidencia ya sea por el id, nombre
        * <br></br>
        de la tarea, colaborador, area o estado.
        * <br></br>
        * <br></br>
        * Segun la palabra escrita, el sorter, filtrara y mostrara solo las tareas
        * <br></br>
        que coincidan con la palabra escrita.
        * <br></br>
        * <br></br>
        * y algo interesante, segun lo que tengamos seleccionado en ambos combos,
        * <br></br>
        el sorter filtrara y mostrara unicamente solo las tareas que coincidan.
        * <br></br>
        * Ejemplo:
        * <br></br>
        * cmbColab: Joel de la O
        * <br></br>
        * cmbEstados: COMPLETADA
        * <br></br>
        * <br></br>
        * Mostrara unicamente todas aquellas tareas que el colaborador asignado
        * <br></br>
        * ya completo.Tambien afecta con el txtBuscador, segun lo seleccionado
        * <br></br>
        * en los combos.
    */
    public void aplicarFiltros() {
    if (sorter == null) 
        return;

        ArrayList<RowFilter<DefaultTableModel, Integer>> filtros = new ArrayList<>();

        String colab = (String) cmbColab.getSelectedItem();
        if (colab != null && !colab.equals("TODOS")) {
            filtros.add(RowFilter.regexFilter("^" + Pattern.quote(colab) + "$", 2));
        }

        String estado = (String) cmbEstado.getSelectedItem();
        if (estado != null && !estado.equals("TODOS")) {
            filtros.add(RowFilter.regexFilter("^" + Pattern.quote(estado) + "$", 4));
        }

        String texto = txtBuscador.getText().trim();
        if (!texto.isEmpty()) {
            filtros.add(RowFilter.regexFilter("(?i)" + Pattern.quote(texto), 1, 2, 3));
        }

    sorter.setRowFilter(RowFilter.andFilter(filtros));
    }
    
    public static void llenarComboColab() {
        GestorUsuarios gestorU = new GestorUsuarios();
        
        String[] UsuarioEstatico = new String[gestorU.getListaUsuarios().size() + 1];
        UsuarioEstatico[0] = "TODOS";
        
        for(int i = 1; i < UsuarioEstatico.length; i++) {
            UsuarioEstatico[i] = gestorU.getListaUsuarios().get(i - 1).getNombreCompleto();
        }
        
        cmbColab.setModel(new DefaultComboBoxModel<>(UsuarioEstatico));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cmbColab = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtBuscador = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        btnAgregar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnReporte = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaTareas = new javax.swing.JTable();

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(1024, 640));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Colaborador");

        cmbColab.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel2.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Estado");

        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TODOS","PENDIENTE", "EN_PROCESO", "COMPLETADA", "RETRASADA" }));

        jLabel3.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Buscar");

        btnLimpiar.setBackground(new java.awt.Color(59, 77, 240));
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbColab, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBuscador, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbColab, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(txtBuscador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        btnAgregar.setBackground(new java.awt.Color(186, 210, 236));
        btnAgregar.setForeground(new java.awt.Color(20, 26, 61));
        btnAgregar.setText("Agregar");
        btnAgregar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnAgregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        btnEditar.setBackground(new java.awt.Color(186, 210, 236));
        btnEditar.setForeground(new java.awt.Color(20, 26, 61));
        btnEditar.setText("Editar");
        btnEditar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnEliminar.setBackground(new java.awt.Color(186, 210, 236));
        btnEliminar.setForeground(new java.awt.Color(20, 26, 61));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnReporte.setBackground(new java.awt.Color(186, 210, 236));
        btnReporte.setForeground(new java.awt.Color(20, 26, 61));
        btnReporte.setText("Generar Reporte Por Area");
        btnReporte.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        btnReporte.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 521, Short.MAX_VALUE)
                .addComponent(btnReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(38, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        add(jPanel2, java.awt.BorderLayout.PAGE_END);

        tablaTareas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaTareas);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        // TODO add your handling code here:
        JDCrud dialogo = new JDCrud((JFrame) SwingUtilities.getWindowAncestor(this), true, gestor);
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
        
        navegador.marcarCambios();
        actualizarTabla();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
       
        int filaSeleccionada = tablaTareas.getSelectedRow();
        
        if(filaSeleccionada != -1) {
            Tarea tarea = gestor.obtenerTodasLasTareas().get(filaSeleccionada);
        
            JDCrud dialogo = new JDCrud((JFrame) SwingUtilities.getWindowAncestor(this), true, tarea, gestor);
            dialogo.setLocationRelativeTo(this);
            dialogo.setVisible(true);
            
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            navegador.marcarCambios();
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No se selecciono ninguna fila", "fila Invalida", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        cmbColab.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        txtBuscador.setText("");
        aplicarFiltros();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tablaTareas.getSelectedRow();
        
        if(filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "No se selecciono ninguna fila", "fila Invalida", JOptionPane.WARNING_MESSAGE);
        } else {
            Tarea t = gestor.obtenerTodasLasTareas().get(filaSeleccionada);
            gestor.eliminarTarea(t.getId());
            JOptionPane.showMessageDialog(this, "tarea eliminada correctamente!", "tarea Eliminada", JOptionPane.INFORMATION_MESSAGE);
            actualizarTabla();
            navegador.marcarCambios();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnReporte;
    private static javax.swing.JComboBox<String> cmbColab;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaTareas;
    private javax.swing.JTextField txtBuscador;
    // End of variables declaration//GEN-END:variables
}
