/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package govtask.core.gui;

import govtask.core.GestorTareas;
import govtask.core.Tarea;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author joeld
 */
public class PanelSubAlterno extends javax.swing.JPanel {
    private TableRowSorter<DefaultTableModel> sorter;
    private Navegador navPrincipal;
    private static DefaultTableModel modelo;
    private static GestorTareas gestor;
    /**
     * Creates new form PanelSubAlterno
     */
    public PanelSubAlterno(Navegador navPrincipal, GestorTareas gestor) {
        initComponents();
        this.navPrincipal = navPrincipal;
        PanelSubAlterno.gestor = gestor;
        String[] columnas = {"ID", "Tarea", "Area", "Estado"};
        
        // inicializamos el modelo y dejamos que solo la columna estado sea editable
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                // solo la columna 3 es editable
                return columna == 3;
            }
        };
        
         tablaTareas.setModel(modelo);
        
        // detectar que hubieron cambios en el estado de una tarea y marcar que hubo cambios.
        modelo.addTableModelListener(e ->  {
            if(e.getType() == TableModelEvent.UPDATE && e.getColumn() == 3) {
                int fila = e.getFirstRow();
                String id = (String) modelo.getValueAt(fila, 0);
                String nuevoEstado = (String) modelo.getValueAt(fila, 3);
                
                // obtenemos las tareas del colaborador logueado
                Tarea t = null;
                for (Tarea tarea : gestor.obtenerTodasLasTareas()) {
                    if(tarea.getId().equals(id)) {
                        t = tarea;
                        break;
                    }
                }
                
                // verificamos que se encontro la tarea y si hubo un cambio real de estado
                if(t != null && !t.getEstado().equals(nuevoEstado)) {
                    gestor.actualizarEstadoTarea(id, nuevoEstado);
                    navPrincipal.marcarCambios();
                }
            }
        });
        
       /* 
        inicializamos la clase tableRowSorter que nos servira en el momento
        que busquemos tareas en el buscador(txtBuscador)
        */
        sorter = new TableRowSorter<>(modelo);
        tablaTareas.setRowSorter(sorter);
        
        // creamos el combo de estados
        JComboBox<String> cmbEstados = new JComboBox<>(
                new String[]{"PENDIENTE", "EN PROCESO", "COMPLETADA"}
        );
        
        // abrimos un comboBox en la columna de Estado para cambiar el estado de la tarea
        
        tablaTareas.getColumnModel().getColumn(3).setCellEditor(new DefaultCellEditor(cmbEstados));
        
        // hacemos la llamada actualizarTabla cuando la tabla se muestre
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                actualizarTabla();
                
            }
        });
        
         // llamamos a aplicarFiltros para que actualice la tabla segun la accion que se haga(insertar,remover,eliminar, cambiar)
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
        
         /* coloreamos la columna de estado segun el estado en el que esta
            para identificar con mas facilidad los estado de la tarea
         */
        tablaTareas.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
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
    
    /*
        Este metodo filtra segun la seleccion o escritura que hagamos en
        las distintas opciones que tenemos en la gui para filtrar.
        
        tenemos el txtBuscador. tomamos la palabra que se escribe en el textField
        y usamos regex para buscar alguna coincidencia ya sea por el id, nombre
        de la tarea, colaborador, area o estado.
        
        Segun la palabra escrita, el sorter, filtrara y mostrara solo las tareas
        que coincidan con la palabra escrita.
    */
    public void aplicarFiltros() {
    if (sorter == null) 
        return;

        ArrayList<RowFilter<DefaultTableModel, Integer>> filtros = new ArrayList<>();

        String texto = txtBuscador.getText().trim();
        if (!texto.isEmpty()) {
            filtros.add(RowFilter.regexFilter("(?i)" + Pattern.quote(texto), 0, 1, 2, 3));
        }

        sorter.setRowFilter(RowFilter.andFilter(filtros));
    }
    
    public static void actualizarTabla() {
        modelo.setRowCount(0);
        
        for(Tarea t: gestor.obtenerTareasPorColaborador(PanelLogin.usuarioLogueado.getNombreCompleto())) {
            Object[] tarea = {
                t.getId(),
                t.getNombreTarea(),
                t.getArea(),
                t.getEstado()
            };
            modelo.addRow(tarea);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        txtBuscador = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaTareas = new javax.swing.JTable();

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(1024, 640));
        setLayout(new java.awt.BorderLayout());

        btnFiltrar.setBackground(new java.awt.Color(24, 77, 240));
        btnFiltrar.setForeground(new java.awt.Color(255, 255, 255));
        btnFiltrar.setText("limpiar");
        btnFiltrar.addActionListener(this::btnFiltrarActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(734, Short.MAX_VALUE)
                .addComponent(txtBuscador, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnFiltrar)
                .addGap(48, 48, 48))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscador, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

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

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
           // TODO add your handling code here:
           txtBuscador.setText("");
           actualizarTabla();
    }//GEN-LAST:event_btnFiltrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaTareas;
    private javax.swing.JTextField txtBuscador;
    // End of variables declaration//GEN-END:variables
}
