
package vista;
import control.Negocio;
import modelo.Chofer;

import javax.swing.*;
import java.util.regex.Pattern;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class formChofer extends javax.swing.JFrame {
    private final Negocio obj = new Negocio();

    public formChofer() {
        initComponents();
        cboEstadoCivil.removeAllItems();
        cboEstadoCivil.addItem("Soltero");
        cboEstadoCivil.addItem("Casado");
        cboEstadoCivil.addItem("Divorciado");
        cboEstadoCivil.addItem("Viudo");

        cboTipoVehiculo.removeAllItems();
        cboTipoVehiculo.addItem("Bus interprovincial");
        cboTipoVehiculo.addItem("Camión");
        cboTipoVehiculo.addItem("Van");
        cboTipoVehiculo.addItem("Auto");

        cboDisponibilidad.removeAllItems();
        cboDisponibilidad.addItem("Inmediata");
        cboDisponibilidad.addItem("Por turnos");
        cboDisponibilidad.addItem("Fines de semana");

        // Listeners
        btnRegistrar.addActionListener(e -> registrarChofer());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
    }
private void limpiarFormulario() {
        txtNombre.setText("");
        txtDNI.setText("");
        txtFechaNac.setText("");
        txtLicencia.setText("");
        txtVencimientoLic.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        cboEstadoCivil.setSelectedIndex(0);
        cboTipoVehiculo.setSelectedIndex(0);
        cboDisponibilidad.setSelectedIndex(0);
    }

    private boolean validarCorreo(String correo) {
        if (correo == null || correo.isEmpty()) return true; // opcional: aceptar vacío
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";
        return Pattern.compile(regex).matcher(correo).matches();
    }

    private void registrarChofer() {
        String nombre = txtNombre.getText().trim();
        String dni = txtDNI.getText().trim();
        String fechaNacRaw = txtFechaNac.getText().trim(); // puede venir dd/MM/yyyy o yyyy-MM-dd
        String licencia = txtLicencia.getText().trim();
        String vencLicRaw = txtVencimientoLic.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        String estadoCivil = (String) cboEstadoCivil.getSelectedItem();
        String tipoVeh = (String) cboTipoVehiculo.getSelectedItem();
        String disponibilidad = (String) cboDisponibilidad.getSelectedItem();

        // Validaciones básicas
        if (nombre.isEmpty() || dni.isEmpty() || licencia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre, DNI y Número de Licencia son obligatorios.");
            return;
        }
        if (!dni.matches("\\d{6,12}")) {
            JOptionPane.showMessageDialog(this, "DNI inválido. Debe ser sólo números (6-12 dígitos).");
            return;
        }
        if (!telefono.isEmpty() && !telefono.matches("[\\d\\-+ ()]{6,20}")) {
            JOptionPane.showMessageDialog(this, "Teléfono inválido. Revise el formato.");
            return;
        }
        if (!validarCorreo(correo)) {
            JOptionPane.showMessageDialog(this, "Correo electrónico inválido.");
            return;
        }

        // Normalizar fecha(s) a yyyy-MM-dd cuando sea posible
        String fechaNacNorm = normalizeDate(fechaNacRaw);
        String vencLicNorm = normalizeDate(vencLicRaw);

        // Crear objeto Chofer (modelo)
        Chofer c = new Chofer();
        c.setIdcod(licencia);                // uso de licencia como IDCOD
        c.setChonom(nombre);
        c.setChofin(fechaNacNorm); // puede quedar null o yyyy-MM-dd

        // nuevos campos
        c.setDireccion(direccion);
        c.setTelefono(telefono);
        c.setEmail(correo);
        c.setEstadoCivil(estadoCivil);
        c.setTipoVeh(tipoVeh);
        c.setDisponibilidad(disponibilidad);

        // CHOCAT: primera letra del tipo de vehículo (o 'F' si vacía)
        c.setChocat(tipoVeh != null && tipoVeh.length() > 0 ? tipoVeh.substring(0,1) : "F");

        // sueldo/choque: usaremos 0 por defecto; puedes derivarlo según disponibilidad o tipo
        c.setChosba(0.0);

        // Ejecutar inserción en background
        btnRegistrar.setEnabled(false);
        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return obj.agregarChofer(c);
            }

            @Override
            protected void done() {
                btnRegistrar.setEnabled(true);
                try {
                    boolean ok = get();
                    if (ok) {
                        JOptionPane.showMessageDialog(formChofer.this, "Chofer registrado correctamente.");
                        limpiarFormulario();
                    } else {
                        JOptionPane.showMessageDialog(formChofer.this, "No se pudo registrar el chofer. Revisa la consola para detalles.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(formChofer.this, "Error al registrar: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        }.execute();
    }

    // Normaliza "dd/MM/yyyy" -> "yyyy-MM-dd", acepta ya "yyyy-MM-dd". Devuelve null si vacío o no parseable.
    private String normalizeDate(String raw) {
    if (raw == null) return null;
    raw = raw.trim();
    if (raw.isEmpty()) return null;

    // Reemplazar separadores comunes por '-'
    String r = raw.replace('/', '-');

    // Intento 1: yyyy-M-d (acepta meses/días sin 0)
    try {
        java.time.format.DateTimeFormatter f1 = java.time.format.DateTimeFormatter.ofPattern("yyyy-M-d");
        java.time.LocalDate ld1 = java.time.LocalDate.parse(r, f1);
        return ld1.toString(); // yyyy-MM-dd
    } catch (Exception ignored) {}

    // Intento 2: d-M-yyyy (dd-MM-yyyy o d-M-yyyy)
    try {
        java.time.format.DateTimeFormatter f2 = java.time.format.DateTimeFormatter.ofPattern("d-M-yyyy");
        java.time.LocalDate ld2 = java.time.LocalDate.parse(r, f2);
        return ld2.toString();
    } catch (Exception ignored) {}

    // Intento 3: ISO (strict yyyy-MM-dd)
    try {
        java.time.LocalDate ldIso = java.time.LocalDate.parse(r); // ISO
        return ldIso.toString();
    } catch (Exception ignored) {}

    // No se pudo parsear: devolvemos null para que backend lo trate
    return null;
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtDNI = new javax.swing.JTextField();
        txtFechaNac = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtLicencia = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cboEstadoCivil = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        cboTipoVehiculo = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        cboDisponibilidad = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        txtVencimientoLic = new javax.swing.JTextField();

        jLabel1.setText("NOMBRE:");

        jLabel2.setText("DNI:");

        jLabel3.setText("FECHANAC:");

        jLabel4.setText("NroLICENCIA:");

        jLabel5.setText("DIRECCION:");

        jLabel6.setText("TELEFONO:");

        jLabel7.setText("ESTADO CIVIL:");

        cboEstadoCivil.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setText("CORREO:");

        jLabel10.setText("TIPO de VEHICULO:");

        cboTipoVehiculo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel11.setText("DISPONIVILIDAD:");

        cboDisponibilidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnRegistrar.setText("REGISTRAR");

        btnLimpiar.setText("LIMPIAR");

        jLabel9.setText("VENCIMIENTO:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(cboEstadoCivil, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(18, 18, 18)
                                .addComponent(txtLicencia, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6)
                            .addComponent(jLabel8))
                        .addGap(39, 39, 39))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(203, 203, 203))))
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(btnRegistrar)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel11)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(cboDisponibilidad, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(51, 51, 51)
                                    .addComponent(jLabel10)
                                    .addGap(18, 18, 18)
                                    .addComponent(cboTipoVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(63, 63, 63)
                                    .addComponent(btnLimpiar))))
                        .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(271, 271, 271)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtVencimientoLic))))
                .addGap(37, 37, 37))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLicencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(txtVencimientoLic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboEstadoCivil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(cboTipoVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(cboDisponibilidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnLimpiar))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(formChofer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(formChofer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(formChofer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(formChofer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formChofer().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboDisponibilidad;
    private javax.swing.JComboBox<String> cboEstadoCivil;
    private javax.swing.JComboBox<String> cboTipoVehiculo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtFechaNac;
    private javax.swing.JTextField txtLicencia;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtVencimientoLic;
    // End of variables declaration//GEN-END:variables
}
