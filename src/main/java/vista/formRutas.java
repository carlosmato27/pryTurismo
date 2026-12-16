
package vista;
import control.Negocio;
import modelo.Viaje;
import modelo.Pasajero;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class formRutas extends javax.swing.JFrame {
    private final Negocio obj = new Negocio();
    
    public formRutas() {
        initComponents();
        btnCalcular.addActionListener(e -> calcularPagoParaPasajeroSeleccionado());
        btnRecargarRutas.addActionListener(e -> cargaRutasEnCombo());
         cargaRutasEnCombo();
    }
    
private void cargaRutasEnCombo() {
        cboRuta.removeAllItems();
        cboRuta.addItem("Seleccione una ruta...");
        // Obtenemos rutas desde BD (podrías implementar lisRuta en Negocio si quieres)
        // Aquí usaré consulta directa rápida via Negocio: no existe lisRuta aún, así que cargamos RUTA desde BD:
        // Para simplicidad reutilizamos obj.lisViajesPorRuta para descubrir rutas? Mejor crear un pequeño método ad-hoc.
        // Para no cambiar Negocio más, ejecutamos una consulta básica aquí (rápida) usando Negocio?? 
        // En lugar de hacer consultas directas, vamos a suponer que el proyecto ya tiene una forma de listar rutas.
        // Para mantener todo agrupado y simple, haremos una pequeña carga via SQL dentro de un SwingWorker:
        new SwingWorker<List<String>, Void>() {
            @Override
            protected List<String> doInBackground() throws Exception {
                java.util.List<String> rutas = new java.util.ArrayList<>();
                String sql = "SELECT RUTCOD, RUTNOM FROM RUTA ORDER BY RUTNOM";
                try (java.sql.Connection cn = util.MySQLConexion.getConexion();
                     java.sql.PreparedStatement st = cn.prepareStatement(sql);
                     java.sql.ResultSet rs = st.executeQuery()) {
                    while (rs.next()) {
                        rutas.add(rs.getString(1) + " - " + rs.getString(2));
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                return rutas;
            }

            @Override
            protected void done() {
                try {
                    List<String> rutas = get();
                    for (String r : rutas) {
                        cboRuta.addItem(r);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(formRutas.this, "Error cargando rutas: " + ex.getMessage());
                }
            }
        }.execute();
    }

    // Carga viajes en la tabla segun ruta seleccionada
    private void llenaViajesPorRuta(final String rutcod) {
        new SwingWorker<List<Viaje>, Void>() {
            @Override
            protected List<Viaje> doInBackground() throws Exception {
                return obj.lisViajesPorRuta(rutcod);
            }

            @Override
            protected void done() {
                try {
                    List<Viaje> lista = get();
                    DefaultTableModel dt = (DefaultTableModel) tabViajes.getModel();
                    dt.setRowCount(0);
                    for (Viaje v : lista) {
                        Object[] r = {v.getVianro(), v.getViafch(), v.getViahrs(), v.getBusnro()};
                        dt.addRow(r);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(formRutas.this, "Error cargando viajes: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        }.execute();
    }

    // Cargar pasajeros de un viaje seleccionado
    private void llenaPasajeros(final String vianro) {
        new SwingWorker<List<Pasajero>, Void>() {
            @Override
            protected List<Pasajero> doInBackground() throws Exception {
                return obj.lisPasajerosPorViaje(vianro);
            }

            @Override
            protected void done() {
                try {
                    List<Pasajero> lista = get();
                    DefaultTableModel dt = (DefaultTableModel) tabPasajeros.getModel();
                    dt.setRowCount(0);
                    for (Pasajero p : lista) {
                        Object[] r = {p.getBolnro(), p.getNom_pas(), p.getNro_asi(), p.getTipo(), String.format("%.2f", p.getPago())};
                        dt.addRow(r);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(formRutas.this, "Error cargando pasajeros: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        }.execute();
    }

    // Calcula el pago para el pasajero seleccionado usando el COSVIA del viaje
    private void calcularPagoParaPasajeroSeleccionado() {
        int fViaje = tabViajes.getSelectedRow();
        if (fViaje < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione primero un viaje en la tabla.");
            return;
        }
        String vianro = tabViajes.getValueAt(fViaje, 0).toString();

        int fPas = tabPasajeros.getSelectedRow();
        if (fPas < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un pasajero en la tabla.");
            return;
        }

        double factor = 1.0;
        if (rbNino.isSelected()) factor = 0.5;       // 50% (paga la mitad)
        else if (rbEstudiante.isSelected()) factor = 0.7; // 30% descuento => paga 70%
        else if (rbAdulto.isSelected()) factor = 1.0;     // 0% descuento

        // obtener costo del viaje
        Viaje v = obj.getViaje(vianro);
        if (v == null) {
            JOptionPane.showMessageDialog(this, "No se pudo obtener el costo del viaje.");
            return;
        }
        double costo = v.getCosvia();
        double pagoCalculado = costo * factor;

        // actualizar tabla (columna Pago es la 4, índice 4 si tenemos 0..4) 
        DefaultTableModel dt = (DefaultTableModel) tabPasajeros.getModel();
        dt.setValueAt(String.format("%.2f", pagoCalculado), fPas, 4);

        // opcional: mostrar en un label o campo
        txtPagoCalculado.setText(String.format("%.2f", pagoCalculado));
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabViajes = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        txtPagoCalculado = new javax.swing.JTextField();
        rbAdulto = new javax.swing.JRadioButton();
        rbEstudiante = new javax.swing.JRadioButton();
        rbNino = new javax.swing.JRadioButton();
        cboRuta = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabPasajeros = new javax.swing.JTable();
        btnCalcular = new javax.swing.JButton();
        btnRecargarRutas = new javax.swing.JButton();

        jLabel1.setText("RUTAS");

        tabViajes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "VIANRO", "FECHA", "HORA", "BUS"
            }
        ));
        tabViajes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabViajesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabViajes);

        jLabel2.setText("PAGO TOTAL");

        buttonGroup1.add(rbAdulto);
        rbAdulto.setText("ADULTO");

        buttonGroup1.add(rbEstudiante);
        rbEstudiante.setText("ESTUDIANTE");

        buttonGroup1.add(rbNino);
        rbNino.setText("NIÑO");

        cboRuta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboRuta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboRutaActionPerformed(evt);
            }
        });

        tabPasajeros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "BOLNRO", "Nombre", "Asiento", "Tipo ", "Pago "
            }
        ));
        jScrollPane2.setViewportView(tabPasajeros);

        btnCalcular.setText("CALCULAR");

        btnRecargarRutas.setText("RECARGA");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cboRuta, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRecargarRutas)
                        .addGap(48, 48, 48)
                        .addComponent(rbAdulto)
                        .addGap(18, 18, 18)
                        .addComponent(rbEstudiante)
                        .addGap(35, 35, 35)
                        .addComponent(rbNino))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 776, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 726, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPagoCalculado, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(btnCalcular)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cboRuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbAdulto)
                    .addComponent(rbEstudiante)
                    .addComponent(rbNino)
                    .addComponent(btnRecargarRutas))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPagoCalculado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(btnCalcular))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboRutaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboRutaActionPerformed
        Object sel = cboRuta.getSelectedItem();
        if (sel == null) return;
        String s = sel.toString();
        if (s.equals("Seleccione una ruta...")) return;
        String[] parts = s.split(" - ", 2);
        String rutcod = parts[0].trim();
        llenaViajesPorRuta(rutcod);
    }//GEN-LAST:event_cboRutaActionPerformed

    private void tabViajesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabViajesMouseClicked
       int f = tabViajes.getSelectedRow();
        if (f >= 0) {
            String vianro = tabViajes.getValueAt(f, 0).toString();
            llenaPasajeros(vianro);
    }//GEN-LAST:event_tabViajesMouseClicked
}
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
            java.util.logging.Logger.getLogger(formRutas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(formRutas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(formRutas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(formRutas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formRutas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnRecargarRutas;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cboRuta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JRadioButton rbAdulto;
    private javax.swing.JRadioButton rbEstudiante;
    private javax.swing.JRadioButton rbNino;
    private javax.swing.JTable tabPasajeros;
    private javax.swing.JTable tabViajes;
    private javax.swing.JTextField txtPagoCalculado;
    // End of variables declaration//GEN-END:variables
}
