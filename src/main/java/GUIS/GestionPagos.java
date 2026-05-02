/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUIS;


import Clases.Hotel;
import javax.swing.JOptionPane;

/**
 *
 * @author Marco
 */
public class GestionPagos extends javax.swing.JFrame {
    
    private Hotel hotel;

    /**
     * Creates new form RegistrarHabitaciones
     */
    public GestionPagos() {
        this.hotel = Hotel.getInstance();
        initComponents();
        configurarInterfaz();
    }
    
    private void configurarInterfaz() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);  
        setLocationRelativeTo(null);
        setTitle("Gestion de Pagos - " + hotel.getNombreCompletoTrabajador());
        
        // Configurar ComboBox de metodos de pago
        ComboTipo.removeAllItems();
        ComboTipo.addItem("Efectivo");
        ComboTipo.addItem("Tarjeta de Credito");
        ComboTipo.addItem("Tarjeta de Debito");
        ComboTipo.addItem("Transferencia");
        
        jComboBox1.removeAllItems();
        jComboBox1.addItem("Factura");
        jComboBox1.addItem("Boleta");
        
        // Agregar listeners para autocompletado
        configurarAutocompletado();
    }
    
    private void configurarAutocompletado() {
        // Listener para código de alojamiento
        jTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                autocompletarPorCodigoAlojamiento();
            }
        });
        
        // Listener para número de habitación
        txtHabitacion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                autocompletarPorHabitacion();
            }
        });
    }
    
    private void autocompletarPorCodigoAlojamiento() {
        String codigoTexto = jTextField2.getText().trim();
        if (codigoTexto.length() >= 2) { // Buscar cuando tenga al menos 2 caracteres
            try {
                // Extraer número del código (ej: A001 -> 1)
                String numeroStr = codigoTexto.replace("A", "").replace("a", "");
                if (!numeroStr.isEmpty()) {
                    int codigo = Integer.parseInt(numeroStr);
                    System.out.println("DEBUG: Buscando alojamiento con código: " + codigo);
                    
                    Clases.NodoAlojamiento nodoAloj = hotel.getListaA().buscarAlojamiento(codigo);
                    
                    if (nodoAloj != null) {
                        Clases.Alojamiento alojamiento = nodoAloj.getInfo();
                        System.out.println("DEBUG: Alojamiento encontrado");
                        System.out.println("DEBUG: Cliente: " + alojamiento.getCli());
                        System.out.println("DEBUG: Habitación: " + alojamiento.getHab());
                        
                        // Autocompletar campos
                        txtHabitacion.setText(String.valueOf(alojamiento.getHab().getnHabitacion()));
                        
                        // Verificar si el cliente es null
                        if (alojamiento.getCli() != null) {
                            String nombreCliente = (alojamiento.getCli().getNombre() != null ? alojamiento.getCli().getNombre() : "Sin nombre");
                            String apellidoCliente = (alojamiento.getCli().getApellido() != null ? alojamiento.getCli().getApellido() : "Sin apellido");
                            jTextField3.setText(nombreCliente + " " + apellidoCliente);
                        } else {
                            jTextField3.setText("Cliente no encontrado");
                        }
                        
                        jTextField4.setText(alojamiento.getFechaEntrada() + " - " + alojamiento.getFechaSalida());
                        
                        // Calcular totales
                        calcularTotales(alojamiento);
                    } else {
                        System.out.println("DEBUG: No se encontró alojamiento con código: " + codigo);
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("DEBUG: Error de formato: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("DEBUG: Error general: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    private void autocompletarPorHabitacion() {
        String habitacionTexto = txtHabitacion.getText().trim();
        if (habitacionTexto.length() >= 2) { // Buscar cuando tenga al menos 2 caracteres
            try {
                int numeroHabitacion = Integer.parseInt(habitacionTexto);
                
                // Buscar alojamiento por número de habitación
                Clases.NodoAlojamiento actual = hotel.getListaA().getCab();
                while (actual != null) {
                    Clases.Alojamiento alojamiento = actual.getInfo();
                    if (alojamiento.getHab().getnHabitacion() == numeroHabitacion) {
                        // Autocompletar campos
                        jTextField2.setText("A" + String.format("%03d", alojamiento.getCodigo()));
                        jTextField3.setText(alojamiento.getCli().getNombre() + " " + alojamiento.getCli().getApellido());
                        jTextField4.setText(alojamiento.getFechaEntrada() + " - " + alojamiento.getFechaSalida());
                        
                        // Calcular totales
                        calcularTotales(alojamiento);
                        break;
                    }
                    actual = actual.getSgte();
                }
            } catch (NumberFormatException e) {
                // Ignorar errores de formato mientras se escribe
            }
        }
    }
    
    private void calcularTotales(Clases.Alojamiento alojamiento) {
        try {
            System.out.println("DEBUG: Calculando totales...");
            System.out.println("DEBUG: Precio por noche: " + alojamiento.getHab().getPagoNoche());
            System.out.println("DEBUG: Número de noches: " + alojamiento.getNumNoches());
            
            double precioPorNoche = alojamiento.getHab().getPagoNoche();
            int numeroNoches = alojamiento.getNumNoches();
            
            double subtotal = precioPorNoche * numeroNoches;
            double igv = subtotal * 0.18;
            double total = subtotal + igv;
            
            System.out.println("DEBUG: Subtotal: " + subtotal);
            System.out.println("DEBUG: IGV: " + igv);
            System.out.println("DEBUG: Total: " + total);
            
            txtEstado.setText(String.format("%.2f", subtotal));
            jTextField1.setText(String.format("%.2f", total));
        } catch (Exception e) {
            System.out.println("Error al calcular totales: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void limpiarFormulario() {
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        txtHabitacion.setText("");
        txtEstado.setText("");
        jTextField1.setText("");
        ComboTipo.setSelectedIndex(0);
        jComboBox1.setSelectedIndex(0);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblEstado = new javax.swing.JLabel();
        txtEstado = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        lblHabitacion = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblTipo = new javax.swing.JLabel();
        ComboTipo = new javax.swing.JComboBox<>();
        txtHabitacion = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblEstado.setText("Total de hospedaje :");

        txtEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEstadoActionPerformed(evt);
            }
        });

        jButton2.setText("Generar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Actualizar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        lblHabitacion.setText("N° Habitacion:");

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel1.setText("Gestion de Pagos");

        lblTipo.setText("Tipo de Comprobante :");

        ComboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Efectivo", "Tarjeta", "Transferencia" }));
        ComboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboTipoActionPerformed(evt);
            }
        });

        jButton1.setText("Registar Pago");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setText("Total a pagar :");

        jLabel3.setText("Codigo de Alojamiento: ");

        jLabel4.setText("Tipo de pago :");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Factura", "Boleta" }));

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTipo)
                            .addComponent(lblEstado)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(68, 68, 68))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ComboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(147, 147, 147)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField2)
                            .addComponent(jTextField3)
                            .addComponent(jTextField4)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblHabitacion)
                                    .addGap(69, 69, 69)
                                    .addComponent(txtHabitacion))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jButton1)
                                    .addGap(47, 47, 47)
                                    .addComponent(jButton3)
                                    .addGap(42, 42, 42)
                                    .addComponent(jButton2))
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(125, 125, 125)
                                    .addComponent(jLabel1))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(65, 65, 65))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addGap(34, 34, 34)
                .addComponent(jLabel3)
                .addGap(20, 20, 20)
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHabitacion)
                    .addComponent(txtHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTipo))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ComboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3)
                    .addComponent(jButton2)
                    .addComponent(jButton1))
                .addGap(34, 34, 34))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // Generar comprobante de pago
        try {
            String codigoAlojamiento = jTextField2.getText().trim();
            if (codigoAlojamiento.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar el codigo de alojamiento");
                return;
            }
            
            // Buscar alojamiento por codigo
            int codigo = Integer.parseInt(codigoAlojamiento.replace("A", ""));
            Clases.NodoAlojamiento nodoAloj = hotel.getListaA().buscarAlojamiento(codigo);
            
            if (nodoAloj == null) {
                JOptionPane.showMessageDialog(this, "No se encontro el alojamiento con codigo: " + codigoAlojamiento);
                return;
            }
            
            Clases.Alojamiento alojamiento = nodoAloj.getInfo();
            double total = alojamiento.getHab().getPagoNoche() * alojamiento.getNumNoches();
            double igv = total * 0.18;
            double totalConIgv = total + igv;
            
            String tipoComprobante = (String) jComboBox1.getSelectedItem();
            String metodoPago = (String) ComboTipo.getSelectedItem();
            
            StringBuilder comprobante = new StringBuilder();
            comprobante.append("========== COMPROBANTE DE PAGO ==========\n");
            comprobante.append("Tipo: ").append(tipoComprobante).append("\n");
            comprobante.append("Codigo: ").append(codigoAlojamiento).append("\n");
            comprobante.append("Cliente: ").append(alojamiento.getCli().getNombre()).append(" ").append(alojamiento.getCli().getApellido()).append("\n");
            comprobante.append("Habitacion: ").append(alojamiento.getHab().getnHabitacion()).append("\n");
            comprobante.append("Noches: ").append(alojamiento.getNumNoches()).append("\n");
            comprobante.append("Precio/noche: S/. ").append(String.format("%.2f", alojamiento.getHab().getPagoNoche())).append("\n");
            comprobante.append("----------------------------------------\n");
            comprobante.append("Subtotal: S/. ").append(String.format("%.2f", total)).append("\n");
            comprobante.append("IGV (18%): S/. ").append(String.format("%.2f", igv)).append("\n");
            comprobante.append("TOTAL: S/. ").append(String.format("%.2f", totalConIgv)).append("\n");
            comprobante.append("----------------------------------------\n");
            comprobante.append("Metodo de Pago: ").append(metodoPago).append("\n");
            comprobante.append("Fecha: ").append(new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date()));
            
            JOptionPane.showMessageDialog(this, comprobante.toString(), "Comprobante Generado", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Codigo de alojamiento invalido");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al generar comprobante: " + e.getMessage());
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEstadoActionPerformed

    private void ComboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboTipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboTipoActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // Actualizar datos del alojamiento
        try {
            String codigoAlojamiento = jTextField2.getText().trim();
            if (codigoAlojamiento.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar el codigo de alojamiento");
                return;
            }
            
            // Buscar alojamiento por codigo
            int codigo = Integer.parseInt(codigoAlojamiento.replace("A", ""));
            Clases.NodoAlojamiento nodoAloj = hotel.getListaA().buscarAlojamiento(codigo);
            
            if (nodoAloj == null) {
                JOptionPane.showMessageDialog(this, "No se encontro el alojamiento con codigo: " + codigoAlojamiento);
                return;
            }
            
            Clases.Alojamiento alojamiento = nodoAloj.getInfo();
            
            // Actualizar campos con la informacion del alojamiento
            txtHabitacion.setText(String.valueOf(alojamiento.getHab().getnHabitacion()));
            jTextField3.setText(alojamiento.getCli().getNombre() + " " + alojamiento.getCli().getApellido());
            jTextField4.setText(alojamiento.getFechaEntrada() + " - " + alojamiento.getFechaSalida());
            
            // Calcular totales
            double subtotal = alojamiento.getHab().getPagoNoche() * alojamiento.getNumNoches();
            double igv = subtotal * 0.18;
            double total = subtotal + igv;
            
            txtEstado.setText(String.format("%.2f", subtotal));
            jTextField1.setText(String.format("%.2f", total));
            
            JOptionPane.showMessageDialog(this, "Datos actualizados correctamente");
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Codigo de alojamiento invalido");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar datos: " + e.getMessage());
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Registrar pago
        try {
            String codigoAlojamiento = jTextField2.getText().trim();
            String totalPagar = jTextField1.getText().trim();
            String metodoPago = (String) ComboTipo.getSelectedItem();
            String tipoComprobante = (String) jComboBox1.getSelectedItem();
            
            if (codigoAlojamiento.isEmpty() || totalPagar.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe completar todos los campos obligatorios");
                return;
            }
            
            // Validar que el alojamiento existe
            int codigo = Integer.parseInt(codigoAlojamiento.replace("A", ""));
            Clases.NodoAlojamiento nodoAloj = hotel.getListaA().buscarAlojamiento(codigo);
            
            if (nodoAloj == null) {
                JOptionPane.showMessageDialog(this, "No se encontro el alojamiento con codigo: " + codigoAlojamiento);
                return;
            }
            
            double monto = Double.parseDouble(totalPagar);
            
            // Confirmar el pago
            String mensajeConfirmacion = String.format(
                "¿Confirmar pago?\n\nMonto: S/. %.2f\nMetodo: %s\nComprobante: %s", 
                monto, metodoPago, tipoComprobante
            );
            
            int confirmacion = JOptionPane.showConfirmDialog(this, 
                mensajeConfirmacion,
                "Confirmar Pago", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                // Registrar el pago (aquí podrías guardar en un archivo o base de datos)
                String mensajeExito = String.format(
                    "✅ Pago registrado exitosamente\n\nCodigo: %s\nMonto: S/. %.2f\nMetodo: %s", 
                    codigoAlojamiento, monto, metodoPago
                );
                
                JOptionPane.showMessageDialog(this, mensajeExito, "Pago Exitoso", JOptionPane.INFORMATION_MESSAGE);
                
                // Limpiar formulario
                limpiarFormulario();
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Monto invalido. Ingrese un numero valido");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar pago: " + e.getMessage());
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
     
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboTipo;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblHabitacion;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JTextField txtEstado;
    private javax.swing.JTextField txtHabitacion;
    // End of variables declaration//GEN-END:variables
}
