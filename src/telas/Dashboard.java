package telas;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import telas.MenuPrincipal;

public class Dashboard extends javax.swing.JFrame {

    private String tipoUsuario;
    
    public Dashboard() {
        initComponents();
        setLocationRelativeTo(null);
    }

    public Dashboard(String tipo) {
        initComponents();
        setLocationRelativeTo(null);
        this.tipoUsuario = tipo;        
        this.addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowActivated(java.awt.event.WindowEvent e) {
            carregarDashboard();
        }
        });
    }
    
    public void carregarDashboard(){
        try {
            Connection conn = Conexao.conectar();
            String sqlProdutos = "SELECT COUNT(*) AS total FROM produtos";
            PreparedStatement pstProdutos = conn.prepareStatement(sqlProdutos);
            ResultSet rsProdutos = pstProdutos.executeQuery();
        if(rsProdutos.next()){
            lblProdutos.setText("Produtos: " + rsProdutos.getInt("total"));
        }

        String sqlUsuarios = "SELECT COUNT(*) AS total FROM usuarios";
        PreparedStatement pstUsuarios = conn.prepareStatement(sqlUsuarios);
        ResultSet rsUsuarios = pstUsuarios.executeQuery();

        if(rsUsuarios.next()){
            lblUsuarios.setText("Usuários: " + rsUsuarios.getInt("total"));
        }

        String sqlCategorias = "SELECT COUNT(*) AS total FROM categorias";
        PreparedStatement pstCategorias = conn.prepareStatement(sqlCategorias);
        ResultSet rsCategorias = pstCategorias.executeQuery();

        if(rsCategorias.next()){
            lblCategorias.setText("Categorias: " + rsCategorias.getInt("total"));
        }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblProdutos = new javax.swing.JLabel();
        lblUsuarios = new javax.swing.JLabel();
        lblCategorias = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblProdutos.setText("Produtos: 0");

        lblUsuarios.setText("Usuários: 0");

        lblCategorias.setText("Categorias: 0");

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnVoltar)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblCategorias, javax.swing.GroupLayout.DEFAULT_SIZE, 89, Short.MAX_VALUE)
                        .addComponent(lblUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblProdutos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(277, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(lblProdutos)
                .addGap(26, 26, 26)
                .addComponent(lblUsuarios)
                .addGap(27, 27, 27)
                .addComponent(lblCategorias)
                .addGap(29, 29, 29)
                .addComponent(btnVoltar)
                .addContainerGap(103, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        MenuPrincipal tela = new MenuPrincipal(this.tipoUsuario); 
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblCategorias;
    private javax.swing.JLabel lblProdutos;
    private javax.swing.JLabel lblUsuarios;
    // End of variables declaration//GEN-END:variables
}