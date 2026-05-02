/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUIS;

import Clases.Hotel;
import Clases.Reserva;
import Clases.NodoReserva;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Usuario
 */
public class ListaReserva extends javax.swing.JFrame {
    
    private Hotel hotel;
    private DefaultTableModel modelo;

    /**
     * Creates new form ListaReserva
     */
    public ListaReserva() {
        this.hotel = Hotel.getInstance();
        initComponents();
        configurarInterfaz();
    }
    
    private void configurarInterfaz() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);  
        setLocationRelativeTo(null);
        setTitle("Lista de Reservas - " + hotel.getNombreCompletoTrabajador());
        
        // Configurar tabla
        String[] columnas = {"Código", "Cliente", "Trabajador", "N°Habitacion", "T.Habitacion", "F.Entrada", "F.Salida", "Estado"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer la tabla no editable
            }
        };
        jTable1.setModel(modelo);
        
        cargarReservas();
        
        // Ajustar ancho de columnas
        ajustarAnchoColumnas();
    }
    
    private void ajustarAnchoColumnas() {
        // Hacer más anchas las columnas de Código y N°Habitacion
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(80);  // Código
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(100); // N°Habitacion
        
        // Ajustar otras columnas según necesidad
        jTable1.getColumnModel().getColumn(5).setPreferredWidth(100); // F.Entrada
        jTable1.getColumnModel().getColumn(6).setPreferredWidth(100); // F.Salida
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(150); // Cliente
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(150); // Trabajador
    }
    
    private void cargarReservas() {
        try {
            modelo.setRowCount(0);
            NodoReserva actual = hotel.getListaR().getCab();
            
            while (actual != null) {
                Reserva reserva = actual.getReserva();
                
                if (reserva != null) {
                    // Formatear fechas como dd/MM/yyyy
                    String fechaEntrada = formatearFecha(reserva.getFechaEntrada());
                    String fechaSalida = formatearFecha(reserva.getFechaSalida());
                    
                    // Obtener datos evitando null
                    String numeroHab = (reserva.getHabitacion() != null) ? 
                        String.valueOf(reserva.getHabitacion().getnHabitacion()) : "";
                    
                    String tipoHab = (reserva.getHabitacion() != null) ? 
                        reserva.getHabitacion().getTipo() : "";
                    
                    String cliente = "";
                    if (reserva.getCliente() != null) {
                        cliente = (reserva.getCliente().getNombre() != null ? reserva.getCliente().getNombre() : "") + " " +
                                  (reserva.getCliente().getApellido() != null ? reserva.getCliente().getApellido() : "");
                    }
                    
                    String trabajador = "";
                    if (reserva.getTrabajador() != null) {
                        trabajador = (reserva.getTrabajador().getNombre() != null ? reserva.getTrabajador().getNombre() : "") + " " +
                                     (reserva.getTrabajador().getApellido() != null ? reserva.getTrabajador().getApellido() : "");
                    }
                    
                    // Limpiar espacios extra
                    cliente = cliente.trim().isEmpty() ? "" : cliente;
                    trabajador = trabajador.trim().isEmpty() ? "" : trabajador;
                    
                    Object[] fila = {
                        reserva.getCodigo(),
                        cliente,
                        trabajador,
                        numeroHab,
                        tipoHab,
                        fechaEntrada,
                        fechaSalida,
                        reserva.getEstado()
                    };
                    modelo.addRow(fila);
                }
                actual = actual.getSgte();
            }
            
            // Si no hay datos
            if (modelo.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, 
                    "No hay reservas registradas", 
                    "Lista vacía", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al cargar reservas: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para formatear fechas como dd/MM/yyyy
    private String formatearFecha(java.util.Date fecha) {
        if (fecha == null) return "";
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            return sdf.format(fecha);
        } catch (Exception e) {
            return "";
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

        jLabel1 = new javax.swing.JLabel();
        btnModificar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        btnFiltrar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        ComboTipo = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("LISTA RESERVA");

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnActualizar.setText("ActualizarLista");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Codigo", "Cliente", "Trabajador", "N°Habitacion", "T.Habitacion", "F.Entrada", "F.Salida", "Estado"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel3.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel3.setText("N° Habitación :");

        jLabel2.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel2.setText("Codigo :");

        jLabel5.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel5.setText("Trabajador :");

        jLabel4.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel4.setText("Cliente :");

        jLabel7.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel7.setText("Fecha de Salida :");

        jLabel6.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel6.setText("Fecha de Entrada :");

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnFiltrar.setText("Filtrar");
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel8.setText("Tipo :");

        ComboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todas", "Simple", "Suite", "Familiar" }));
        ComboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboTipoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel2))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel5))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel4)))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel6))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7)
                                        .addGap(11, 11, 11)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnFiltrar)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel8)
                                        .addGap(18, 18, 18)
                                        .addComponent(ComboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(59, 59, 59)
                                        .addComponent(btnBuscar))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnModificar)
                                .addGap(69, 69, 69)
                                .addComponent(btnActualizar)
                                .addGap(79, 79, 79)
                                .addComponent(btnVolver)))
                        .addGap(33, 33, 33))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(475, 475, 475))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 982, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 66, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel8)
                                .addComponent(ComboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnBuscar))
                        .addGap(18, 26, Short.MAX_VALUE)
                        .addComponent(btnFiltrar)
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(27, 27, 27)))
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnModificar)
                    .addComponent(btnActualizar)
                    .addComponent(btnVolver))
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ComboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboTipoActionPerformed
        // TODO add your handling code here:
        cargarReservas();
    }//GEN-LAST:event_ComboTipoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
         String codigo = jTextField1.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un codigo para buscar");
            return;
        }
        
        // Buscar reserva
        NodoReserva actual = hotel.getListaR().getCab();
        boolean encontrado = false;
        
        while (actual != null && !encontrado) {
            Reserva reserva = actual.getReserva();
            if (reserva != null && String.valueOf(reserva.getCodigo()).equals(codigo)) {
                // Llenar campos con datos encontrados
                String numeroHab = "N/A";
                if (reserva.getHabitacion() != null) {
                    numeroHab = String.valueOf(reserva.getHabitacion().getnHabitacion());
                }
                jTextField2.setText(numeroHab);
                
                String cliente = "";
                if (reserva.getCliente() != null) {
                    cliente = (reserva.getCliente().getNombre() != null ? reserva.getCliente().getNombre() : "") + 
                              " " + (reserva.getCliente().getApellido() != null ? reserva.getCliente().getApellido() : "");
                }
                jTextField3.setText(cliente.trim());
                
                String trabajador = "";
                if (reserva.getTrabajador() != null) {
                    trabajador = (reserva.getTrabajador().getNombre() != null ? reserva.getTrabajador().getNombre() : "") + 
                                 " " + (reserva.getTrabajador().getApellido() != null ? reserva.getTrabajador().getApellido() : "");
                }
                jTextField4.setText(trabajador.trim());
                
                encontrado = true;
            }
            actual = actual.getSgte();
        }
        
        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "No se encontro reserva con codigo: " + codigo);
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = jTable1.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una reserva de la tabla");
            return;
        }
        
        String codigo = String.valueOf(jTable1.getValueAt(filaSeleccionada, 0));
        JOptionPane.showMessageDialog(this, "Funcionalidad de modificar reserva " + codigo + " pendiente de implementar");
   
    
    
   
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        // TODO add your handling code here:
         this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        // TODO add your handling code here:
        // Filtrar por campos
        String codigo = jTextField1.getText().trim();
        String numHabitacion = jTextField2.getText().trim();
        String cliente = jTextField3.getText().trim();
        String trabajador = jTextField4.getText().trim();
        
        if (codigo.isEmpty() && numHabitacion.isEmpty() && cliente.isEmpty() && trabajador.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese al menos un criterio de filtro");
            return;
        }
        
        // Limpiar tabla y filtrar
        modelo.setRowCount(0);
        NodoReserva actual = hotel.getListaR().getCab();
        boolean hayResultados = false;
        
        while (actual != null) {
            Reserva reserva = actual.getReserva();
            if (reserva != null) {
                boolean coincide = true;
                
                // Filtrar por código
                if (!codigo.isEmpty() && !String.valueOf(reserva.getCodigo()).equals(codigo)) {
                    coincide = false;
                }
                
                // Filtrar por número de habitación
                if (coincide && !numHabitacion.isEmpty()) {
                    if (reserva.getHabitacion() == null || !String.valueOf(reserva.getHabitacion().getnHabitacion()).equals(numHabitacion)) {
                        coincide = false;
                    }
                }
                
                // Filtrar por cliente
                if (coincide && !cliente.isEmpty()) {
                    String nombreCliente = "";
                    if (reserva.getCliente() != null) {
                        nombreCliente = (reserva.getCliente().getNombre() != null ? reserva.getCliente().getNombre() : "") + 
                                        " " + (reserva.getCliente().getApellido() != null ? reserva.getCliente().getApellido() : "");
                    }
                    if (!nombreCliente.toLowerCase().contains(cliente.toLowerCase())) {
                        coincide = false;
                    }
                }
                
                // Filtrar por trabajador
                if (coincide && !trabajador.isEmpty()) {
                    String nombreTrabajador = "";
                    if (reserva.getTrabajador() != null) {
                        nombreTrabajador = (reserva.getTrabajador().getNombre() != null ? reserva.getTrabajador().getNombre() : "") + 
                                           " " + (reserva.getTrabajador().getApellido() != null ? reserva.getTrabajador().getApellido() : "");
                    }
                    if (!nombreTrabajador.toLowerCase().contains(trabajador.toLowerCase())) {
                        coincide = false;
                    }
                }
                
                if (coincide) {
                    // Formatear fechas como dd/MM/yyyy
                    String fechaEntrada = formatearFecha(reserva.getFechaEntrada());
                    String fechaSalida = formatearFecha(reserva.getFechaSalida());
                    
                    String numeroHab = (reserva.getHabitacion() != null) ? 
                        String.valueOf(reserva.getHabitacion().getnHabitacion()) : "";
                    
                    String tipoHab = (reserva.getHabitacion() != null) ? 
                        reserva.getHabitacion().getTipo() : "";
                    
                    String nombreCliente = "";
                    if (reserva.getCliente() != null) {
                        nombreCliente = (reserva.getCliente().getNombre() != null ? reserva.getCliente().getNombre() : "") + " " +
                                      (reserva.getCliente().getApellido() != null ? reserva.getCliente().getApellido() : "");
                    }
                    
                    String nombreTrabajador = "";
                    if (reserva.getTrabajador() != null) {
                        nombreTrabajador = (reserva.getTrabajador().getNombre() != null ? reserva.getTrabajador().getNombre() : "") + " " +
                                         (reserva.getTrabajador().getApellido() != null ? reserva.getTrabajador().getApellido() : "");
                    }
                    
                    // Limpiar espacios extra
                    nombreCliente = nombreCliente.trim().isEmpty() ? "" : nombreCliente;
                    nombreTrabajador = nombreTrabajador.trim().isEmpty() ? "" : nombreTrabajador;
                    
                    Object[] fila = {
                        reserva.getCodigo(),
                        nombreCliente,
                        nombreTrabajador,
                        numeroHab,
                        tipoHab,
                        fechaEntrada,
                        fechaSalida,
                        reserva.getEstado()
                    };
                    modelo.addRow(fila);
                    hayResultados = true;
                }
            }
            actual = actual.getSgte();
        }
        
        if (!hayResultados) {
            JOptionPane.showMessageDialog(this, "No se encontraron reservas con los criterios especificados");
            cargarReservas(); // Recargar toda la tabla
        }
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
         cargarReservas(); 
        JOptionPane.showMessageDialog(this, "Lista actualizada correctamente");
    }//GEN-LAST:event_btnActualizarActionPerformed
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ListaReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ListaReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ListaReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ListaReserva.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ListaReserva().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboTipo;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}