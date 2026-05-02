package GUIS;

import Clases.Hotel;
import Clases.Cliente;
import Clases.Habitacion;
import Clases.Reserva;
import Clases.NodoHabitacion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import java.util.Date;
import Clases.ListaEnlazada;
import Clases.Nodo;
import Repositorios.ClienteRepositorio;

/**
 *
 * @author Usuario
 */
public class RegistrarReserva extends javax.swing.JFrame {

    private Hotel hotel;
    private DefaultTableModel modeloClientes;
    private DefaultTableModel modeloHabitaciones;
    private DefaultTableModel modeloReserva;
    private Cliente clienteSeleccionado;
    private TableRowSorter<DefaultTableModel> sorterClientes;

    /**
     * Creates new form RegistrarReserva
     */
    public RegistrarReserva() {
        this.hotel = Hotel.getInstance();
        initComponents();
        configurarInterfaz();
        cargarDatos();
    }

    private void configurarInterfaz() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("Registrar Reserva - " + hotel.getNombreCompletoTrabajador());

        // Configurar modelos de tablas
        String[] columnasClientes = {"Código", "Nombre", "Apellido", "DNI", "Teléfono"};
        modeloClientes = new DefaultTableModel(columnasClientes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer tabla no editable
            }
        };
        jTableClientes.setModel(modeloClientes);

        // Configurar TableRowSorter para búsqueda
        sorterClientes = new TableRowSorter<>(modeloClientes);
        jTableClientes.setRowSorter(sorterClientes);

        String[] columnasHabitaciones = {"Número", "Tipo", "Precio/Noche", "Estado"};
        modeloHabitaciones = new DefaultTableModel(columnasHabitaciones, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        jTableHabitaciones.setModel(modeloHabitaciones);

        String[] columnasReserva = {"Habitación", "Tipo", "Precio", "Noches", "Subtotal"};
        modeloReserva = new DefaultTableModel(columnasReserva, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        jTableReserva.setModel(modeloReserva);

        // Configurar ComboBox
        ComboTipoHa.removeAllItems();
        ComboTipoHa.addItem("Todos");
        ComboTipoHa.addItem("Simple");
        ComboTipoHa.addItem("Familiar");
        ComboTipoHa.addItem("Suite");

        lblTrabajador.setText("Trabajador: " + hotel.getNombreCompletoTrabajador());

        // Agregar listeners para selección
        jTableClientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarCliente();
            }
        });

        // Listener para selección de habitaciones
        jTableHabitaciones.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarHabitacion();
            }
        });

        // Listener para filtro de habitaciones
        ComboTipoHa.addActionListener(e -> cargarHabitacionesDisponibles());

        // Listener para campo de búsqueda de clientes
        txtBuscarCliente.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filtrarClientes();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filtrarClientes();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filtrarClientes();
            }
        });
    }

    private void filtrarClientes() {
        String texto = txtBuscarCliente.getText().trim();
        if (texto.length() == 0) {
            sorterClientes.setRowFilter(null);
        } else {
            try {
                // Intentar buscar por DNI (número)
                Integer.parseInt(texto);
                sorterClientes.setRowFilter(RowFilter.regexFilter("(?i)" + texto, 3)); // Columna DNI
            } catch (NumberFormatException e) {
                // Buscar por nombre o apellido (texto)
                sorterClientes.setRowFilter(RowFilter.regexFilter("(?i)" + texto, 1, 2)); // Columnas Nombre y Apellido
            }
        }
    }

    private void seleccionarCliente() {
        int filaSeleccionada = jTableClientes.getSelectedRow();
        if (filaSeleccionada != -1) {
            int modelIndex = jTableClientes.convertRowIndexToModel(filaSeleccionada);
            String dniCliente = modeloClientes.getValueAt(modelIndex, 3).toString();

            // Buscar el cliente con el nuevo repositorio
            ClienteRepositorio repoCli = new ClienteRepositorio();
            ListaEnlazada<Cliente> lista = repoCli.recuperarTodos();
            Nodo<Cliente> actual = lista.getCab();

            while (actual != null) {
                if (String.valueOf(actual.getInfo().getDni()).equals(dniCliente)) {
                    clienteSeleccionado = actual.getInfo();
                    lblClienteSeleccionado.setText("Cliente: " + clienteSeleccionado.getNombre()
                            + " " + clienteSeleccionado.getApellido()
                            + " | DNI: " + clienteSeleccionado.getDni());
                    break;
                }
                actual = actual.getSgte();
            }
        }
    }

    private void seleccionarHabitacion() {
        int filaSeleccionada = jTableHabitaciones.getSelectedRow();
        if (filaSeleccionada != -1) {
            int modelIndex = jTableHabitaciones.convertRowIndexToModel(filaSeleccionada);
            String numeroHabitacion = modeloHabitaciones.getValueAt(modelIndex, 0).toString();
            String tipoHabitacion = modeloHabitaciones.getValueAt(modelIndex, 1).toString();
            String precio = modeloHabitaciones.getValueAt(modelIndex, 2).toString();

            lblHabitacionSeleccionada.setText("Habitación: " + numeroHabitacion
                    + " | Tipo: " + tipoHabitacion
                    + " | " + precio);
        }
    }

    private void cargarDatos() {
        cargarClientes();
        cargarHabitacionesDisponibles();
    }

    private void cargarClientes() {
        modeloClientes.setRowCount(0);

        // Usamos el nuevo repositorio
        ClienteRepositorio repoCli = new ClienteRepositorio();
        ListaEnlazada<Cliente> lista = repoCli.recuperarTodos();
        Nodo<Cliente> actual = lista.getCab();

        while (actual != null) {
            Cliente cliente = actual.getInfo();
            Object[] fila = {
                cliente.getCodigoCli(),
                cliente.getNombre(),
                cliente.getApellido(),
                cliente.getDni(),
                cliente.getTelefono()
            };
            modeloClientes.addRow(fila);
            actual = actual.getSgte();
        }
    }

    private void cargarHabitacionesDisponibles() {
        modeloHabitaciones.setRowCount(0);
        NodoHabitacion actual = hotel.getListaH().getCab();
        String tipoFiltro = (String) ComboTipoHa.getSelectedItem();

        while (actual != null) {
            Habitacion hab = actual.getInfo();

            // Filtrar por tipo y estado disponible
            if (hab.getEstado().equals("Disponible")
                    && (tipoFiltro.equals("Todos") || hab.getTipo().equals(tipoFiltro))) {

                Object[] fila = {
                    hab.getnHabitacion(),
                    hab.getTipo(),
                    "S/. " + String.format("%.2f", hab.getPagoNoche()),
                    hab.getEstado()
                };
                modeloHabitaciones.addRow(fila);
            }
            actual = actual.getSgte();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lblClienteSeleccionado = new javax.swing.JLabel();
        lblTrabajador = new javax.swing.JLabel();
        lblEntrada = new javax.swing.JLabel();
        DateEntrada = new com.toedter.calendar.JDateChooser();
        btnVolver = new javax.swing.JButton();
        txtNoches = new javax.swing.JTextField();
        lblTipoHabitacion = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        lblTHabitacion = new javax.swing.JLabel();
        btnAnadir = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        ComboTipoHa = new javax.swing.JComboBox<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTableReserva = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        txtBuscarCliente = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableClientes = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableHabitaciones = new javax.swing.JTable();
        lblHabitacionSeleccionada = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel1.setText("REGISTRAR RESERVA");

        lblClienteSeleccionado.setText("Cliente: Ninguno seleccionado");

        lblTrabajador.setText("Trabajador:");

        lblEntrada.setText("Fecha de Entrada:");

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        lblTipoHabitacion.setText("Habitaciones Disponibles");

        btnRegistrar.setText("Registrar Reserva");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        jLabel3.setText("N° de Noches:");

        lblTHabitacion.setText("Filtrar por Tipo:");

        btnAnadir.setText("Añadir a Reserva");
        btnAnadir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnadirActionPerformed(evt);
            }
        });

        jLabel4.setText("Habitaciones en Reserva");

        ComboTipoHa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Simple", "Familiar", "Suite" }));

        jTableReserva.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Habitación", "Tipo", "Precio/Noche", "Noches", "Subtotal"
            }
        ));
        jScrollPane4.setViewportView(jTableReserva);

        jLabel5.setText("Buscar Cliente (DNI, Nombre o Apellido):");

        jLabel6.setText("Lista de Clientes");

        jTableClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Código", "Nombre", "Apellido", "DNI", "Teléfono"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTableClientes);

        jTableHabitaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "N° Habitación", "Tipo", "Precio/Noche", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTableHabitaciones);

        lblHabitacionSeleccionada.setText("Habitación: Ninguna seleccionada");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblEntrada)
                                        .addGap(18, 18, 18)
                                        .addComponent(DateEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(30, 30, 30)
                                        .addComponent(jLabel3)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtNoches, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblClienteSeleccionado)
                                    .addComponent(lblTrabajador)
                                    .addComponent(jLabel5)
                                    .addComponent(txtBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblTHabitacion)
                                            .addComponent(lblTipoHabitacion)
                                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblHabitacionSeleccionada))
                                        .addGap(30, 30, 30)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(btnAnadir, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 10, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnRegistrar)
                        .addGap(30, 30, 30)
                        .addComponent(btnVolver)
                        .addGap(58, 58, 58))))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(ComboTipoHa, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(lblClienteSeleccionado)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTrabajador)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEntrada)
                    .addComponent(DateEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(txtNoches, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTHabitacion)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ComboTipoHa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTipoHabitacion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblHabitacionSeleccionada))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAnadir)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnVolver))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            // Validar que hay un cliente seleccionado
            if (clienteSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente");
                return;
            }

            // Validar fecha de entrada
            if (DateEntrada.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar la fecha de entrada");
                return;
            }

            // Validar que hay habitaciones en la reserva
            if (modeloReserva.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Debe agregar al menos una habitación");
                return;
            }

            // Crear la reserva
            int codigoReserva = generarCodigoReserva();
            Date fechaEntrada = DateEntrada.getDate();
            Date fechaSalida = new Date(fechaEntrada.getTime() + (7 * 24 * 60 * 60 * 1000)); // 7 días después

            Reserva reserva = new Reserva(
                    codigoReserva,
                    clienteSeleccionado,
                    hotel.getTrabajadorActual(),
                    fechaEntrada,
                    fechaSalida,
                    "Reservada"
            );

            // Agregar a la lista y guardar
            hotel.getListaR().agregarReserva(reserva);
            hotel.getListaR().guardarReservaEnArchivo(reserva);

            JOptionPane.showMessageDialog(this,
                    "✅ Reserva registrada correctamente\n"
                    + "Código: " + codigoReserva + "\n"
                    + "Cliente: " + clienteSeleccionado.getNombre() + " " + clienteSeleccionado.getApellido() + "\n"
                    + "Fecha entrada: " + fechaEntrada);

            // Limpiar formulario
            limpiarFormulario();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "❌ Error al registrar reserva: " + e.getMessage());
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnAnadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnadirActionPerformed
        int filaSeleccionada = jTableHabitaciones.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una habitación");
            return;
        }

        // Validar número de noches
        String nochesTexto = txtNoches.getText().trim();
        if (nochesTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar el número de noches");
            return;
        }

        try {
            int numeroNoches = Integer.parseInt(nochesTexto);
            if (numeroNoches <= 0) {
                JOptionPane.showMessageDialog(this, "El número de noches debe ser mayor a 0");
                return;
            }

            int modelIndex = jTableHabitaciones.convertRowIndexToModel(filaSeleccionada);

            // Obtener datos de la habitación seleccionada
            String numeroHabitacion = modeloHabitaciones.getValueAt(modelIndex, 0).toString();
            String tipoHabitacion = modeloHabitaciones.getValueAt(modelIndex, 1).toString();
            String precioTexto = modeloHabitaciones.getValueAt(modelIndex, 2).toString();

            // Extraer precio numérico
            double precio = Double.parseDouble(precioTexto.replace("S/. ", "").trim());
            double subtotal = precio * numeroNoches;

            Object[] fila = {
                numeroHabitacion,
                tipoHabitacion,
                "S/. " + String.format("%.2f", precio),
                String.valueOf(numeroNoches),
                "S/. " + String.format("%.2f", subtotal)
            };

            modeloReserva.addRow(fila);

            // Limpiar campo de noches para la siguiente habitación
            txtNoches.setText("");

            JOptionPane.showMessageDialog(this, "Habitación añadida a la reserva");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El número de noches debe ser un valor numérico válido");
        }
    }//GEN-LAST:event_btnAnadirActionPerformed

    private int generarCodigoReserva() {
        return (int) (Math.random() * 1000) + 2000;
    }

    private void limpiarFormulario() {
        clienteSeleccionado = null;
        lblClienteSeleccionado.setText("Cliente: Ninguno seleccionado");
        DateEntrada.setDate(null);
        modeloReserva.setRowCount(0);
        txtNoches.setText("");
        txtBuscarCliente.setText("");
        jTableClientes.clearSelection();
        jTableHabitaciones.clearSelection();
        lblHabitacionSeleccionada.setText("Habitación: Ninguna seleccionada");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegistrarReserva().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboTipoHa;
    private com.toedter.calendar.JDateChooser DateEntrada;
    private javax.swing.JButton btnAnadir;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTableClientes;
    private javax.swing.JTable jTableHabitaciones;
    private javax.swing.JTable jTableReserva;
    private javax.swing.JLabel lblClienteSeleccionado;
    private javax.swing.JLabel lblEntrada;
    private javax.swing.JLabel lblHabitacionSeleccionada;
    private javax.swing.JLabel lblTHabitacion;
    private javax.swing.JLabel lblTipoHabitacion;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JTextField txtBuscarCliente;
    private javax.swing.JTextField txtNoches;
    // End of variables declaration//GEN-END:variables
}
