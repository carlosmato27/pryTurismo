
package vista;
import control.Negocio;
import modelo.Pasajero;
import modelo.Viaje;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class formRegistroViaje extends javax.swing.JFrame {
    private final Negocio obj = new Negocio();
  
    public formRegistroViaje() {
        initComponents();
        cboPago.removeAllItems();
       cboPago.addItem("EFECTIVO");
       cboPago.addItem("TARJETA");
        cboPago.addItem("TRANSFERENCIA");
        cargarRutas();
        // listeners
        cboRuta.addActionListener(e -> cargarFechas());
        cboFecha.addActionListener(e -> cargarViajes());
        btnRegistrar.addActionListener(e -> registrarYFacturar());
        // radio group default
        rbAdulto.setSelected(true);
        // payment methods already in combo
    }
private void cargarRutas() {
        cboRuta.removeAllItems();
        cboRuta.addItem("Seleccione...");
        List<modelo.Ruta> rutas = obj.lisRuta();
        for (modelo.Ruta r : rutas) {
            cboRuta.addItem(r.getRutcod() + " - " + r.getRutnom());
        }
    }

    private void cargarFechas() {
        cboFecha.removeAllItems();
        Object sel = cboRuta.getSelectedItem();
        if (sel == null || sel.toString().startsWith("Seleccione")) return;
        String rutcod = sel.toString().split(" - ",2)[0].trim();
        List<String> fechas = obj.lisFechasPorRuta(rutcod);
        cboFecha.addItem("Seleccione...");
        for (String f : fechas) cboFecha.addItem(f);
    }

    private void cargarViajes() {
        cboViaje.removeAllItems();
        Object sRuta = cboRuta.getSelectedItem();
        Object sFecha = cboFecha.getSelectedItem();
        if (sRuta == null || sFecha == null) return;
        if (sRuta.toString().startsWith("Seleccione") || sFecha.toString().startsWith("Seleccione")) return;
        String rutcod = sRuta.toString().split(" - ",2)[0].trim();
        String fecha = sFecha.toString().trim();
        List<Viaje> viajes = obj.lisViajesPorRutaYFecha(rutcod, fecha);
        cboViaje.addItem("Seleccione...");
        for (Viaje v : viajes) {
            String item = v.getVianro() + " - " + v.getViahrs() + " - BUS " + v.getBusnro() + " - S/ " + String.format("%.2f", v.getCosvia());
            cboViaje.addItem(item);
        }
    }

    private void registrarYFacturar() {
        // validar campos
        String nombre = txtNombre.getText().trim();
        String dni = txtDNI.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String asientoStr = txtAsiento.getText().trim();

        if (nombre.isEmpty() || dni.isEmpty() || asientoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete Nombre, DNI y Asiento.");
            return;
        }

        int asiento;
        try {
            asiento = Integer.parseInt(asientoStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Asiento debe ser un número.");
            return;
        }

        Object selViaje = cboViaje.getSelectedItem();
        if (selViaje == null || selViaje.toString().startsWith("Seleccione")) {
            JOptionPane.showMessageDialog(this, "Seleccione un viaje válido.");
            return;
        }

        String vianro = selViaje.toString().split(" - ",2)[0].trim();
        // obtener viaje para costo y bus
        Viaje v = obj.getViaje(vianro);
        if (v == null) {
            JOptionPane.showMessageDialog(this, "No se pudo obtener información del viaje seleccionado.");
            return;
        }
        double costoBase = v.getCosvia();
        int busnro = v.getBusnro();

        // tipo pasajero -> descuento
        double descuento = 0.0;
        if (rbEstudiante.isSelected()) descuento = 0.30; // 30%
        else if (rbNino.isSelected()) descuento = 0.40;   // 40% (según tu pedido)
        else descuento = 0.0; // adulto

        // metodo de pago
        String metodo = cboPago.getSelectedItem() == null ? "EFECTIVO" : cboPago.getSelectedItem().toString();
        double recargo = 0.0;
        if (metodo.equalsIgnoreCase("TARJETA")) recargo = 0.09; // 9%
        // transferencia y efectivo no recargo

        // calcular pago
        double precio = costoBase * (1.0 - descuento);
        precio = precio * (1.0 + recargo);
        // redondeo a 2 decimales
        precio = Math.round(precio * 100.0) / 100.0;

        // generar BOLNRO
        String bolnro = obj.generarNextBolnro();

        // crear pasajero y guardar
        Pasajero p = new Pasajero();
        p.setBolnro(bolnro);
        p.setVianro(vianro);
        p.setNom_pas(nombre);
        p.setNro_asi(asiento);
        // guardamos el tipo texto: A=Adulto, E=Estudiante, N=Niño
        String tipo = rbAdulto.isSelected() ? "A" : (rbEstudiante.isSelected() ? "E" : "N");
        p.setTipo(tipo);
        p.setPago(precio);

        boolean ok = obj.insertarPasajero(p);
        if (!ok) {
            JOptionPane.showMessageDialog(this, "Error al registrar pasajero. Revise la consola.");
            return;
        }

        // mostrar factura en diálogo con la info solicitada
        String factura = String.format(
            "--------- FACTURA ---------\n" +
            "VIANRO: %s\n" +
            "BOLNRO: %s\n" +
            "BUS: %d\n" +
            "ASIENTO: %d\n" +
            "NOMBRE: %s\n" +
            "DNI: %s\n" +
            "METODO PAGO: %s\n" +
            "TIPO: %s\n" +
            "PAGO TOTAL: S/ %.2f\n" +
            "---------------------------",
            vianro, bolnro, busnro, asiento, nombre, dni, metodo, tipo, precio
        );

        JOptionPane.showMessageDialog(this, factura, "Factura", JOptionPane.INFORMATION_MESSAGE);

        // opcional: limpiar campos
        txtNombre.setText("");
        txtDNI.setText("");
        txtTelefono.setText("");
        txtAsiento.setText("");

    }
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtDNI = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cboRuta = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        cboFecha = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        cboViaje = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        cboPago = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        rbAdulto = new javax.swing.JRadioButton();
        rbEstudiante = new javax.swing.JRadioButton();
        jLabel9 = new javax.swing.JLabel();
        txtAsiento = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        rbNino = new javax.swing.JRadioButton();

        jLabel1.setText("INGRESAR NOMBRE:");

        jLabel2.setText("INGRESAR DNI:");

        jLabel3.setText("INGRESAR TELEFONO:");

        jLabel4.setText("RUTA:");

        cboRuta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setText("FECHA:");

        cboFecha.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setText("VIAJE:");

        cboViaje.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel7.setText("TIPO DE PAGO:");

        cboPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setText("PASAJERO:");

        buttonGroup1.add(rbAdulto);
        rbAdulto.setText("ADULTO");

        buttonGroup1.add(rbEstudiante);
        rbEstudiante.setText("ESTUDIANTE");

        jLabel9.setText("ASIENTO:");

        btnRegistrar.setText("REGISTRAR");

        buttonGroup1.add(rbNino);
        rbNino.setText("NIÑO");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41)
                                .addComponent(jLabel4))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel8))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(27, 27, 27)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(rbEstudiante)
                                            .addComponent(rbAdulto)
                                            .addComponent(rbNino)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addComponent(txtAsiento, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(26, 26, 26)
                                        .addComponent(btnRegistrar)))))
                        .addGap(18, 18, 18)
                        .addComponent(cboRuta, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtDNI, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)
                            .addComponent(txtTelefono))
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(cboPago, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18)
                                .addComponent(cboViaje, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cboFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(17, 17, 17))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cboRuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(cboFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cboViaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(rbAdulto)
                    .addComponent(cboPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19)
                .addComponent(rbEstudiante)
                .addGap(18, 18, 18)
                .addComponent(rbNino)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtAsiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegistrar))
                .addContainerGap(27, Short.MAX_VALUE))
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
            java.util.logging.Logger.getLogger(formRegistroViaje.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(formRegistroViaje.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(formRegistroViaje.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(formRegistroViaje.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formRegistroViaje().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cboFecha;
    private javax.swing.JComboBox<String> cboPago;
    private javax.swing.JComboBox<String> cboRuta;
    private javax.swing.JComboBox<String> cboViaje;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JRadioButton rbAdulto;
    private javax.swing.JRadioButton rbEstudiante;
    private javax.swing.JRadioButton rbNino;
    private javax.swing.JTextField txtAsiento;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
