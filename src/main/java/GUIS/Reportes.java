/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUIS;

import Clases.Hotel;
import Clases.NodoReserva;
import Clases.NodoAlojamiento;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

/**
 *
 * @author ESTUDIANTE
 */
public class Reportes extends javax.swing.JFrame {
    
    private Hotel hotel;

    /**
     * Creates new form Ingresos
     */
    public Reportes() {
        this.hotel = Hotel.getInstance();
        initComponents();
        configurarInterfaz();
    }
    
    private void configurarInterfaz() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null);
        setTitle("Reportes del Sistema - " + hotel.getNombreCompletoTrabajador());
    }
    
    private void generarReporte() {
             Date fechaInicio = DateFechaInicio.getDate();
             Date fechaFinal = DateFechaFinal.getDate();
             String codigoHabitacion = txtCodigo.getText().trim();
        
        if (fechaInicio == null || fechaFinal == null) {
        JOptionPane.showMessageDialog(this, "Debe ingresar ambas fechas");
        return;
    }
        if (fechaInicio.after(fechaFinal)) {
        JOptionPane.showMessageDialog(this, "La fecha inicial debe ser anterior a la final");
        return;
    }
       System.out.println("Fecha inicio: " + fechaInicio);
    System.out.println("Fecha final: " + fechaFinal);
    System.out.println("Código habitación: " + codigoHabitacion);
       
        
        // Generar reporte detallado
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE DEL SISTEMA === ");
        reporte.append("Periodo: ").append(new SimpleDateFormat("dd/MM/yyyy").format(fechaInicio));
        reporte.append(" - ").append(new SimpleDateFormat("dd/MM/yyyy").format(fechaFinal)).append(" ");
        
        if (!codigoHabitacion.isEmpty()) {
            reporte.append("Habitacion: ").append(codigoHabitacion).append(" ");
        }
        
        // Contar reservas en el periodo
        int totalReservas = 0;
        int reservasEnPeriodo = 0;
        double ingresosTotales = 0;
        double ingresosEnPeriodo = 0;
        NodoReserva actualR = hotel.getListaR().getCab();
        
        while (actualR != null) {
            totalReservas++;
            double totalReserva = actualR.getReserva().calcularTotal();
            ingresosTotales += totalReserva;
            
            // Verificar si la reserva esta en el periodo
            Date fechaEntrada = actualR.getReserva().getFechaEntrada();
            if (fechaEntrada != null && 
                !fechaEntrada.before(fechaInicio) && 
                !fechaEntrada.after(fechaFinal)) {
                
                // Si se especifico codigo de habitacion, verificar
                boolean incluirReserva = true;
                if (!codigoHabitacion.isEmpty() && actualR.getReserva().getHabitacion() != null) {
                    incluirReserva = String.valueOf(actualR.getReserva().getHabitacion().getnHabitacion()).equals(codigoHabitacion);
                }
                
                if (incluirReserva) {
                    reservasEnPeriodo++;
                    ingresosEnPeriodo += totalReserva;
                }
            }
            
            actualR = actualR.getSgte();
        }
        
        // Contar alojamientos
        int totalAlojamientos = 0;
        NodoAlojamiento actualA = hotel.getListaA().getCab();
        
        while (actualA != null) {
            totalAlojamientos++;
            actualA = actualA.getSgte();
        }
        
        // Estadisticas de habitaciones
        int totalHabitaciones = 0;
        int habitacionesOcupadas = 0;
        int habitacionesDisponibles = 0;
        Clases.NodoHabitacion actualH = hotel.getListaH().getCab();
        
        while (actualH != null) {
            totalHabitaciones++;
            if ("Ocupada".equals(actualH.getInfo().getEstado())) {
                habitacionesOcupadas++;
            } else if ("Disponible".equals(actualH.getInfo().getEstado())) {
                habitacionesDisponibles++;
            }
            actualH = actualH.getSgte();
        }
        
        // Limpiar el reporte anterior y crear el nuevo formato
        reporte.setLength(0);
        reporte.append("========== REPORTE DE HABITACIONES ==========\n");
        reporte.append("Periodo: ").append(new java.text.SimpleDateFormat("dd/MM/yyyy").format(fechaInicio))
               .append(" - ").append(new java.text.SimpleDateFormat("dd/MM/yyyy").format(fechaFinal)).append("\n");
        reporte.append("Habitacion: ").append(codigoHabitacion.isEmpty() ? "Todas" : codigoHabitacion).append("\n\n");
        
        reporte.append("=== ESTADISTICAS GENERALES ===\n");
        reporte.append("Total de Reservas: ").append(totalReservas).append("\n");
        reporte.append("Reservas en el periodo: ").append(reservasEnPeriodo).append("\n");
        reporte.append("Total de Alojamientos: ").append(totalAlojamientos).append("\n");
        reporte.append("Total de Habitaciones: ").append(totalHabitaciones).append("\n");
        reporte.append("Habitaciones Ocupadas: ").append(habitacionesOcupadas).append("\n");
        reporte.append("Habitaciones Disponibles: ").append(habitacionesDisponibles).append("\n\n");
        
        reporte.append("=== INGRESOS ===\n");
        reporte.append("Ingresos Totales: S/. ").append(String.format("%.2f", ingresosTotales)).append("\n");
        reporte.append("Ingresos en el periodo: S/. ").append(String.format("%.2f", ingresosEnPeriodo)).append("\n\n");
        
        if (totalHabitaciones > 0) {
            double porcentajeOcupacion = (habitacionesOcupadas * 100.0) / totalHabitaciones;
            reporte.append("=== OCUPACION ===\n");
            reporte.append("Porcentaje de ocupacion: ").append(String.format("%.1f", porcentajeOcupacion)).append("%\n");
        }
        
        reporte.append("----------------------------------------\n");
        reporte.append("Generado: ").append(new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date()));
        
        JOptionPane.showMessageDialog(this, reporte.toString(), "Reporte Generado", JOptionPane.INFORMATION_MESSAGE);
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
        lblInicio = new javax.swing.JLabel();
        lblFinal = new javax.swing.JLabel();
        DateFechaInicio = new com.toedter.calendar.JDateChooser();
        DateFechaFinal = new com.toedter.calendar.JDateChooser();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel1.setText("REPORTE POR FECHAS");

        lblInicio.setText("Fecha inicial");

        lblFinal.setText("Fecha final");

        lblCodigo.setText("Codigo de Habitacion");

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(149, 149, 149)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblInicio)
                            .addComponent(lblFinal)
                            .addComponent(lblCodigo))
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(DateFechaInicio, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
                            .addComponent(DateFechaFinal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtCodigo))))
                .addContainerGap(26, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addComponent(btnBuscar)
                .addGap(37, 37, 37)
                .addComponent(btnLimpiar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addComponent(btnVolver)
                .addGap(45, 45, 45))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel1)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblInicio)
                    .addComponent(DateFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblFinal)
                    .addComponent(DateFechaFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnVolver))
                .addContainerGap(46, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        generarReporte();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
       DateFechaInicio.setDate(null);
       DateFechaFinal.setDate(null);     
        txtCodigo.setText("");

    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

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
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Reportes().setVisible(true);
            }
        });
    }

 

   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser DateFechaFinal;
    private com.toedter.calendar.JDateChooser DateFechaInicio;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblFinal;
    private javax.swing.JLabel lblInicio;
    private javax.swing.JTextField txtCodigo;
    // End of variables declaration//GEN-END:variables
}
