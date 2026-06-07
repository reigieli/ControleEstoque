package telas;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import telas.MenuPrincipal;

public class TelaProdutos extends javax.swing.JFrame {    
    int idProduto;
    String tipoUsuario;
    
    public TelaProdutos() {
        initComponents();
        setLocationRelativeTo(null);
    }

    public TelaProdutos(String tipo) { 
        initComponents();
        setLocationRelativeTo(null);
        this.tipoUsuario = tipo;       
        carregarComboBoxCategorias();
    }
    
    private void carregarComboBoxCategorias() {
    try {
        Connection conn = Conexao.conectar();
        String sql = "SELECT nome FROM categorias ORDER BY nome ASC";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        cbCategoria.removeAllItems(); 
        cbCategoria.addItem("Selecione uma categoria...");        
        while(rs.next()) {
            cbCategoria.addItem(rs.getString("nome"));
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro ao carregar categorias: " + e);
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Quantidade = new javax.swing.JLabel();
        Preco = new javax.swing.JLabel();
        btnSalvar = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        txtNome = new javax.swing.JTextField();
        txtPreco = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        btnAlterar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cbCategoria = new javax.swing.JComboBox<>();
        txtQuantidade = new javax.swing.JTextField();
        Nome1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
        });

        Quantidade.setText("Quantidade");

        Preco.setText("Preço");

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnListar.setText("Listar");
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Quantidade", "Preço", "Categoria"
            }
        ));
        tabela.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabela);

        btnAlterar.setText("Alterar");
        btnAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarActionPerformed(evt);
            }
        });

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        jLabel1.setText("Categoria");

        cbCategoria.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbCategoriaItemStateChanged(evt);
            }
        });

        Nome1.setText("Nome");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 641, Short.MAX_VALUE)
                        .addGap(101, 101, 101))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(Nome1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtNome)
                        .addGap(111, 111, 111))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Preco, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Quantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtQuantidade)
                            .addComponent(txtPreco))
                        .addGap(111, 111, 111))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cbCategoria, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(109, 109, 109))))
            .addGroup(layout.createSequentialGroup()
                .addGap(157, 157, 157)
                .addComponent(btnSalvar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnListar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAlterar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnExcluir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnVoltar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Nome1)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Quantidade)
                    .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Preco)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvar)
                    .addComponent(btnListar)
                    .addComponent(btnAlterar)
                    .addComponent(btnExcluir)
                    .addComponent(btnVoltar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        Preco.getAccessibleContext().setAccessibleName("Preco");
        btnSalvar.getAccessibleContext().setAccessibleName("btnSalvar");
        btnListar.getAccessibleContext().setAccessibleName("btnListar");
        btnExcluir.getAccessibleContext().setAccessibleName("btnExcluir");
        btnAlterar.getAccessibleContext().setAccessibleName("btnAlterar");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
        try {
        Connection conn = Conexao.conectar();
        String sql;
        PreparedStatement pst;
        if (cbCategoria.getSelectedIndex() == 0 || cbCategoria.getSelectedItem() == null) {
            sql = "SELECT p.id, p.nome, p.quantidade, p.preco, c.nome AS nome_categoria " +
                  "FROM produtos p " +
                  "INNER JOIN categorias c ON p.categoria_id = c.id";
            pst = conn.prepareStatement(sql);            
        } else {
            sql = "SELECT p.id, p.nome, p.quantidade, p.preco, c.nome AS nome_categoria " +
                  "FROM produtos p " +
                  "INNER JOIN categorias c ON p.categoria_id = c.id " +
                  "WHERE c.nome = ?";  
            pst = conn.prepareStatement(sql);
            pst.setString(1, cbCategoria.getSelectedItem().toString());
        }

        ResultSet rs = pst.executeQuery();
        DefaultTableModel model = (DefaultTableModel) tabela.getModel();
        model.setNumRows(0); 

        while(rs.next()){
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getInt("quantidade"),
                rs.getDouble("preco"),
                rs.getString("nome_categoria")
            });
        }
        
        } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro ao filtrar produtos: " + e);
    }//GEN-LAST:event_btnListarActionPerformed
    }
    
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        String nome = txtNome.getText();
        int quantidade = Integer.parseInt(txtQuantidade.getText());
        double preco = Double.parseDouble(txtPreco.getText().replace(",", "."));
    
    if (cbCategoria.getSelectedIndex() == 0) {
        JOptionPane.showMessageDialog(null, "Por favor, selecione uma categoria válida!");
        return;
    }
    
    try {
        Connection conn = Conexao.conectar();        
        String sql = "INSERT INTO produtos (nome, quantidade, preco, categoria_id) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(sql);        

        pst.setString(1, nome);       
        pst.setInt(2, quantidade);    
        pst.setDouble(3, preco);      
        
        String nomeCategoriaSelecionada = cbCategoria.getSelectedItem().toString();
        int idCategoria = buscarIdCategoria(nomeCategoriaSelecionada);
        pst.setInt(4, idCategoria);   
        
        pst.execute();
        JOptionPane.showMessageDialog(null, "Produto saved com sucesso!");  

        txtNome.setText("");
        txtQuantidade.setText("");
        txtPreco.setText("");
        cbCategoria.setSelectedIndex(0);
        
        btnListarActionPerformed(null);; 
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro ao salvar produto: " + e);
    }
    }
    
    private int buscarIdCategoria(String nomeCategoria) {
        int id = 0;
        try {
            Connection conn = Conexao.conectar();
            String sql = "SELECT id FROM categorias WHERE nome = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, nomeCategoria);
            ResultSet rs = pst.executeQuery();        
        if (rs.next()) {
            id = rs.getInt("id");
        }
        } catch (Exception e) {
        System.out.println("Erro ao buscar ID da categoria: " + e);
        }
        return id;     
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        try {
            int linha = tabela.getSelectedRow();
            int id = Integer.parseInt(
            tabela.getValueAt(linha, 0).toString()
            );
            Connection conn = Conexao.conectar();
            String sql = "DELETE FROM produtos WHERE id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            pst.execute();
            JOptionPane.showMessageDialog(null, "Produto excluído!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e);
        }
        btnListarActionPerformed(null);
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        try {
        Connection conn = Conexao.conectar();
        String sql = "UPDATE produtos SET nome=?, quantidade=?, preco=? WHERE id=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        
        pst.setString(1, txtNome.getText()); 
        pst.setInt(2, Integer.parseInt(txtQuantidade.getText())); 
        pst.setDouble(3, Double.parseDouble(txtPreco.getText().replace(",", "."))); 
        pst.setInt(4, idProduto); 
        
        pst.execute();
        JOptionPane.showMessageDialog(null, "Produto alterado!");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro: " + e);
    }
    btnListarActionPerformed(null);
    }//GEN-LAST:event_btnAlterarActionPerformed

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
    }//GEN-LAST:event_formMouseClicked

    private void tabelaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelaMouseClicked
        int linha = tabela.getSelectedRow();
        idProduto = Integer.parseInt(tabela.getValueAt(linha, 0).toString()); 
        txtNome.setText(tabela.getValueAt(linha, 1).toString());              
        txtQuantidade.setText(tabela.getValueAt(linha, 2).toString());        
        txtPreco.setText(tabela.getValueAt(linha, 3).toString());
    }//GEN-LAST:event_tabelaMouseClicked

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        MenuPrincipal tela = new MenuPrincipal(this.tipoUsuario); 
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void cbCategoriaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbCategoriaItemStateChanged
        btnListarActionPerformed(null);
    }//GEN-LAST:event_cbCategoriaItemStateChanged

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
            java.util.logging.Logger.getLogger(TelaProdutos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaProdutos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaProdutos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaProdutos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaProdutos().setVisible(true);
            }
        });
    }

    public void listar(){
            try {
                Connection conn = Conexao.conectar();
                String sql = "SELECT * FROM produtos";
                PreparedStatement pst = conn.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                DefaultTableModel model =
                    (DefaultTableModel) tabela.getModel();
                    model.setNumRows(0);                    
            while(rs.next()){
                model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getInt("quantidade"),
                rs.getDouble("preco")
            });
        }
        } catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Erro: " + e);
    }
}
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Nome1;
    private javax.swing.JLabel Preco;
    private javax.swing.JLabel Quantidade;
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> cbCategoria;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabela;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    private javax.swing.JTextField txtQuantidade;
    // End of variables declaration//GEN-END:variables
}