
package vista;
import control.Negocio;
import modelo.*;
import java.awt.BorderLayout;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;


public class frmGraficoRutasSimple extends javax.swing.JFrame {
    private final Negocio obj = new Negocio();
    
    public frmGraficoRutasSimple() {
        initComponents();
        btnTorta.addActionListener(e -> onTorta());
    btnBarra.addActionListener(e -> onBarra());
    btnLineal.addActionListener(e -> onLineal());

    // 2) opcional: asegurar que panel1 usa BorderLayout (para que el ChartPanel se muestre correctamente)
    panel1.setLayout(new BorderLayout());
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtAn = new javax.swing.JTextField();
        btnTorta = new javax.swing.JButton();
        btnBarra = new javax.swing.JButton();
        btnLineal = new javax.swing.JButton();

        panel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 569, Short.MAX_VALUE)
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 343, Short.MAX_VALUE)
        );

        jLabel1.setText("RUTAS:");

        btnTorta.setText("TORTA");

        btnBarra.setText("BARRA");

        btnLineal.setText("LINEAL");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(panel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(jLabel1)
                        .addGap(30, 30, 30)
                        .addComponent(txtAn, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(btnTorta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBarra)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLineal)))
                .addContainerGap(62, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtAn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnTorta)
                        .addComponent(btnBarra)
                        .addComponent(btnLineal)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 92, Short.MAX_VALUE)
                .addComponent(panel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void onTorta() {
        try {
            List<Map<String,Object>> data = obj.ingresosPorRuta();
            DefaultPieDataset ds = new DefaultPieDataset();
            for (Map<String,Object> m : data) {
                String label = (String) m.get("label");
                double val = ((Number) m.get("value")).doubleValue();
                ds.setValue(label, val);
            }
            JFreeChart gf = ChartFactory.createPieChart("Ingresos por Ruta", ds, true, true, false);
            ChartPanel cp = new ChartPanel(gf);
            panel1.removeAll();
panel1.setLayout(new BorderLayout());
panel1.add(cp, BorderLayout.CENTER);
panel1.revalidate();
panel1.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al generar torta: " + ex.getMessage());
        }
    }

    // Botón Barra -> usa pasajerosPorRuta()
    private void onBarra() {
        try {
            List<Map<String,Object>> data = obj.pasajerosPorRuta();
            DefaultCategoryDataset ds = new DefaultCategoryDataset();
            for (Map<String,Object> m : data) {
                String label = (String) m.get("label");
                int val = ((Number) m.get("value")).intValue();
                ds.setValue(val, "Pasajeros", label);
            }
            JFreeChart gf = ChartFactory.createBarChart("Pasajeros por Ruta", "Ruta", "Cantidad", ds);
            ChartPanel cp = new ChartPanel(gf);
            panel1.removeAll();
panel1.setLayout(new BorderLayout());
panel1.add(cp, BorderLayout.CENTER);
panel1.revalidate();
panel1.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al generar barra: " + ex.getMessage());
        }
    }

    // Botón Lineal -> usa ingresosPorFecha()
    private void onLineal() {
        try {
            List<Map<String,Object>> data = obj.ingresosPorFecha();
            DefaultCategoryDataset ds = new DefaultCategoryDataset();
            for (Map<String,Object> m : data) {
                String fecha = (String) m.get("label"); // yyyy-MM-dd o SIN_FECHA
                double val = ((Number) m.get("value")).doubleValue();
                ds.setValue(val, "Ingresos", fecha);
            }
            JFreeChart gf = ChartFactory.createLineChart("Ingresos por Fecha", "Fecha", "Ingreso", ds);
            ChartPanel cp = new ChartPanel(gf);
            panel1.removeAll();
panel1.setLayout(new BorderLayout());
panel1.add(cp, BorderLayout.CENTER);
panel1.revalidate();
panel1.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al generar lineal: " + ex.getMessage());
        }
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
            java.util.logging.Logger.getLogger(frmGraficoRutasSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmGraficoRutasSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmGraficoRutasSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmGraficoRutasSimple.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmGraficoRutasSimple().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBarra;
    private javax.swing.JButton btnLineal;
    private javax.swing.JButton btnTorta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel panel1;
    private javax.swing.JTextField txtAn;
    // End of variables declaration//GEN-END:variables
}
