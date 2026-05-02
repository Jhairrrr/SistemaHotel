package GUIS;

import Clases.Hotel;
import Clases.Cliente;
import Clases.Habitacion;
import Clases.Alojamiento;
import Clases.NodoHabitacion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import Clases.ListaEnlazada;
import Clases.Nodo;
import Repositorios.ClienteRepositorio;

/**
 *
 * @author Usuario
 */
public class RegistrarAlojamiento extends javax.swing.JFrame {

    private Hotel hotel;
    private Cliente clienteSeleccionado;
    private Habitacion habitacionSeleccionada;
    private DefaultTableModel modeloClientes;
    private TableRowSorter<DefaultTableModel> sorterClientes;

    /**
     * Creates new form RegistrarAlojamiento
     */
    public RegistrarAlojamiento() {
        this.hotel = Hotel.getInstance();
        initComponents();
        configurarInterfaz();
    }

    private void configurarInterfaz() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("Registrar Alojamiento - " + hotel.getNombreCompletoTrabajador());

        lblTrabajador.setText("Trabajador: " + hotel.getNombreCompletoTrabajador());

        // Configurar modelo de tabla de clientes
        String[] columnasClientes = {"Código", "Nombre", "Apellido", "DNI", "Teléfono"};
        modeloClientes = new DefaultTableModel(columnasClientes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaClientes.setModel(modeloClientes);

        // Configurar TableRowSorter para búsqueda
        sorterClientes = new TableRowSorter<>(modeloClientes);
        tablaClientes.setRowSorter(sorterClientes);

        // Configurar ComboBox de tipos de habitación
        ComboTipo.removeAllItems();
        ComboTipo.addItem("Seleccionar tipo...");
        ComboTipo.addItem("Simple");
        ComboTipo.addItem("Familiar");
        ComboTipo.addItem("Suite");

        // Configurar ComboBox de estado
        ComboEstado.removeAllItems();
        ComboEstado.addItem("Check-in");
        ComboEstado.addItem("Ocupada");

        // Generar código de alojamiento
        lblCodigo.setText("Código: A" + String.format("%04d", generarCodigoAlojamiento()));

        // Cargar clientes
        cargarClientes();

        // Configurar listeners
        ComboTipo.addActionListener(e -> cargarHabitacionesDisponibles());
        DateEntrada.addPropertyChangeListener("date", e -> calcularNoches());
        DateSalida.addPropertyChangeListener("date", e -> calcularNoches());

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

        // Listener para selección de cliente en la tabla
        tablaClientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarClienteDeTabla();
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

    private void seleccionarClienteDeTabla() {
        int filaSeleccionada = tablaClientes.getSelectedRow();
        if (filaSeleccionada != -1) {
            int modelIndex = tablaClientes.convertRowIndexToModel(filaSeleccionada);
            String dniCliente = modeloClientes.getValueAt(modelIndex, 3).toString();

            // Buscar el cliente con el nuevo repositorio
            ClienteRepositorio repoCli = new ClienteRepositorio();
            ListaEnlazada<Cliente> lista = repoCli.recuperarTodos();
            Nodo<Cliente> actual = lista.getCab();

            while (actual != null) {
                if (String.valueOf(actual.getInfo().getDni()).equals(dniCliente)) {
                    clienteSeleccionado = actual.getInfo();
                    lblClienteSeleccionado.setText("Cliente seleccionado: "
                            + clienteSeleccionado.getNombre() + " "
                            + clienteSeleccionado.getApellido() + " | DNI: "
                            + clienteSeleccionado.getDni());
                    break;
                }
                actual = actual.getSgte();
            }
        }
    }

    private void cargarHabitacionesDisponibles() {
        String tipoSeleccionado = (String) ComboTipo.getSelectedItem();

        if (tipoSeleccionado == null || tipoSeleccionado.equals("Seleccionar tipo...")) {
            lblInfoHabitacion.setText("Habitación: Seleccione tipo primero");
            return;
        }

        // Buscar habitaciones disponibles del tipo seleccionado
        NodoHabitacion actual = hotel.getListaH().getCab();
        StringBuilder habitacionesDisponibles = new StringBuilder();
        boolean hayDisponibles = false;
        int contador = 0;

        while (actual != null) {
            Habitacion hab = actual.getInfo();
            if (tipoSeleccionado.equals(hab.getTipo()) && "Disponible".equals(hab.getEstado())) {
                if (hayDisponibles) {
                    habitacionesDisponibles.append(", ");
                }
                habitacionesDisponibles.append(hab.getnHabitacion());
                hayDisponibles = true;
                contador++;

                // Seleccionar la primera disponible
                if (habitacionSeleccionada == null) {
                    habitacionSeleccionada = hab;
                    lblInfoHabitacion.setText("Habitación disponible: " + hab.getnHabitacion()
                            + " (S/. " + String.format("%.2f", hab.getPagoNoche()) + "/noche)");
                }
            }
            actual = actual.getSgte();
        }

        if (!hayDisponibles) {
            lblInfoHabitacion.setText("No hay habitaciones disponibles de este tipo");
            habitacionSeleccionada = null;
        } else if (contador > 1) {
            lblInfoHabitacion.setText("Habitaciones disponibles (" + contador + "): " + habitacionesDisponibles.toString());
        }
    }

    private void calcularNoches() {
        if (DateEntrada.getDate() != null && DateSalida.getDate() != null) {
            Date entrada = DateEntrada.getDate();
            Date salida = DateSalida.getDate();

            if (salida.after(entrada)) {
                long diferencia = salida.getTime() - entrada.getTime();
                long noches = TimeUnit.DAYS.convert(diferencia, TimeUnit.MILLISECONDS);
                lblNoches.setText("Nº Noches: " + noches);

                // Calcular total si hay habitación seleccionada
                if (habitacionSeleccionada != null && noches > 0) {
                    double total = habitacionSeleccionada.getPagoNoche() * noches;
                    lblTotal.setText("Total: S/. " + String.format("%.2f", total));
                }
            } else {
                lblNoches.setText("Nº Noches: Fecha inválida");
                lblTotal.setText("Total: S/. 0.00");
            }
        }
    }

    private int generarCodigoAlojamiento() {
        return (int) (Math.random() * 9000) + 1000;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lblClienteSeleccionado = new javax.swing.JLabel();
        lblTrabajador = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        lblEntrada = new javax.swing.JLabel();
        DateEntrada = new com.toedter.calendar.JDateChooser();
        lblSalida = new javax.swing.JLabel();
        DateSalida = new com.toedter.calendar.JDateChooser();
        lblNoches = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblTipoHabitacion = new javax.swing.JLabel();
        ComboTipo = new javax.swing.JComboBox<>();
        lblEstado = new javax.swing.JLabel();
        ComboEstado = new javax.swing.JComboBox<>();
        lblInfoHabitacion = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtBuscarCliente = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel1.setText("REGISTRAR ALOJAMIENTO");

        lblClienteSeleccionado.setText("Cliente seleccionado: Ninguno");

        lblTrabajador.setText("Trabajador:");

        lblCodigo.setText("Código:");

        btnRegistrar.setText("Registrar Alojamiento");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        lblEntrada.setText("Fecha Entrada:");

        lblSalida.setText("Fecha Salida:");

        lblNoches.setText("Nº Noches:");

        lblTotal.setText("Total: S/. 0.00");

        lblTipoHabitacion.setText("Tipo de Habitación:");

        ComboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar tipo...", "Simple", "Familiar", "Suite" }));

        lblEstado.setText("Estado:");

        ComboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Check-in", "Ocupada" }));

        lblInfoHabitacion.setText("Habitación: Seleccione tipo");

        jLabel2.setText("Buscar Cliente (DNI, Nombre o Apellido):");

        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaClientes);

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
                                    .addComponent(lblClienteSeleccionado)
                                    .addComponent(lblTrabajador)
                                    .addComponent(lblCodigo)
                                    .addComponent(jLabel2)
                                    .addComponent(txtBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblEntrada)
                                    .addComponent(lblSalida))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(DateEntrada, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                    .addComponent(DateSalida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(30, 30, 30)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNoches)
                                    .addComponent(lblTotal)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblTipoHabitacion)
                                    .addComponent(lblEstado))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(ComboEstado, 0, 150, Short.MAX_VALUE)
                                    .addComponent(ComboTipo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(lblInfoHabitacion))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnRegistrar)
                        .addGap(30, 30, 30)
                        .addComponent(btnVolver)
                        .addGap(58, 58, 58))))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCodigo)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblEntrada)
                        .addGap(18, 18, 18)
                        .addComponent(lblSalida))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(DateEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(DateSalida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblNoches)
                                .addGap(18, 18, 18)
                                .addComponent(lblTotal)))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipoHabitacion)
                    .addComponent(ComboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstado)
                    .addComponent(ComboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblInfoHabitacion)
                .addGap(30, 30, 30)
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
            // Validaciones
            if (clienteSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente de la lista");
                return;
            }

            if (DateEntrada.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar la fecha de entrada");
                return;
            }

            if (DateSalida.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar la fecha de salida");
                return;
            }

            if (habitacionSeleccionada == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar una habitación disponible");
                return;
            }

            // Calcular noches
            Date entrada = DateEntrada.getDate();
            Date salida = DateSalida.getDate();
            long diferencia = salida.getTime() - entrada.getTime();
            int noches = (int) TimeUnit.DAYS.convert(diferencia, TimeUnit.MILLISECONDS);

            if (noches <= 0) {
                JOptionPane.showMessageDialog(this, "Las fechas son inválidas");
                return;
            }

            // Crear alojamiento
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            int codigo = generarCodigoAlojamiento();

            Alojamiento alojamiento = new Alojamiento(
                    codigo,
                    sdf.format(entrada),
                    sdf.format(salida),
                    noches,
                    1, // número de huéspedes por defecto
                    clienteSeleccionado,
                    hotel.getTrabajadorActual(),
                    habitacionSeleccionada
            );

            // Cambiar estado de la habitación
            habitacionSeleccionada.setEstado("Ocupada");

            // Guardar alojamiento
            hotel.getListaA().agregarAlojamiento(alojamiento);
            hotel.getListaA().guardarAlojamientoEnArchivo(alojamiento);

            JOptionPane.showMessageDialog(this,
                    "✅ Alojamiento registrado correctamente\n"
                    + "Código: A" + String.format("%04d", codigo) + "\n"
                    + "Cliente: " + clienteSeleccionado.getNombre() + " " + clienteSeleccionado.getApellido() + "\n"
                    + "Habitación: " + habitacionSeleccionada.getnHabitacion() + "\n"
                    + "Tipo: " + habitacionSeleccionada.getTipo() + "\n"
                    + "Total noches: " + noches + "\n"
                    + "Total: S/. " + String.format("%.2f", habitacionSeleccionada.getPagoNoche() * noches));

            // Limpiar formulario
            limpiarFormulario();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "❌ Error al registrar alojamiento: " + e.getMessage());
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void limpiarFormulario() {
        DateEntrada.setDate(null);
        DateSalida.setDate(null);
        ComboTipo.setSelectedIndex(0);
        ComboEstado.setSelectedIndex(0);
        lblNoches.setText("Nº Noches:");
        lblTotal.setText("Total: S/. 0.00");
        lblInfoHabitacion.setText("Habitación: Seleccione tipo");
        lblCodigo.setText("Código: A" + String.format("%04d", generarCodigoAlojamiento()));
        txtBuscarCliente.setText("");
        clienteSeleccionado = null;
        habitacionSeleccionada = null;
        lblClienteSeleccionado.setText("Cliente seleccionado: Ninguno");
        tablaClientes.clearSelection();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegistrarAlojamiento().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboEstado;
    private javax.swing.JComboBox<String> ComboTipo;
    private com.toedter.calendar.JDateChooser DateEntrada;
    private com.toedter.calendar.JDateChooser DateSalida;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblClienteSeleccionado;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblEntrada;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblInfoHabitacion;
    private javax.swing.JLabel lblNoches;
    private javax.swing.JLabel lblSalida;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTipoHabitacion;
    private javax.swing.JLabel lblTrabajador;
    private javax.swing.JTable tablaClientes;
    private javax.swing.JTextField txtBuscarCliente;
    // End of variables declaration//GEN-END:variables
}
