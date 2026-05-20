package com.feitv.view;

import com.feitv.controller.UsuarioController;
import com.feitv.controller.VideoController;
import com.feitv.model.Video;

import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * Tela principal do catálogo de vídeos do FEItv.
 *
 * <p>Exibe a tabela de vídeos disponíveis com suporte a busca por título.
 * Permite curtir, descurtir e navegar para os detalhes de um vídeo selecionado.
 * Toda lógica de negócio é delegada ao {@link com.feitv.controller.VideoController}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 */
public class TelaPrincipal extends javax.swing.JPanel {

    private final VideoController videoController = new VideoController();
    private List<Video> videosExibidos;

    public TelaPrincipal() {
        initComponents();
        configurarTabela();
        carregarTodosVideos();
    }

    // ── Apenas exibição ───────────────────────────────────────────────────────

    private void configurarTabela() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"Título", "Tipo", "Ano", "Gênero", "Curtidas"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        jTable2.setModel(modelo);
        jTable2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTable2.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) atualizarLabelSelecao();
        });
    }

    private void carregarTodosVideos() {
        videosExibidos = videoController.listarTodos();
        preencherTabela(videosExibidos);
    }

    private void preencherTabela(List<Video> videos) {
        DefaultTableModel modelo = (DefaultTableModel) jTable2.getModel();
        modelo.setRowCount(0);
        for (Video v : videos) {
            modelo.addRow(new Object[]{
                v.getTitulo(), v.getTipo(), v.getAnoLancamento(),
                v.getGenero(), v.getCurtidas()
            });
        }
    }

    private Video getVideoSelecionado() {
        int linha = jTable2.getSelectedRow();
        if (linha < 0 || videosExibidos == null || linha >= videosExibidos.size()) return null;
        return videosExibidos.get(linha);
    }

    private void atualizarLabelSelecao() {
        Video v = getVideoSelecionado();
        jLabel2.setText(v != null ? "Vídeo selecionado: " + v.getTitulo() : "Vídeo selecionado:");
    }

    private void mostrarAviso(String msg) {
        javax.swing.JOptionPane.showMessageDialog(this, msg, "Aviso",
                javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    private void atualizarCurtidasNaTabela(Video v) {
        jTable2.setValueAt(videoController.getCurtidas(v), jTable2.getSelectedRow(), 4);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {{null,null,null,null},{null,null,null,null}},
            new String [] {"Title 1","Title 2","Title 3","Title 4"}
        ));
        jScrollPane2.setViewportView(jTable1);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("FEItv");

        jButton1.setBackground(new java.awt.Color(51, 153, 255));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Buscar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {{null,null,null,null,null}},
            new String [] {"Título","Tipo","Ano","Gênero","Curtidas"}
        ));
        jScrollPane3.setViewportView(jTable2);
        jScrollPane1.setViewportView(jScrollPane3);

        jButton2.setText(" Minhas Listas");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Sair");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel2.setText("Vídeo selecionado:");

        jButton4.setText("Ver Detalhes");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setText("Curtir");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jButton6.setText("Descurtir");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(199, 199, 199)
                                .addComponent(jButton4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton6))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 483, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton3)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 259, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String termo = jTextField1.getText().trim();
        Object[] resultado = videoController.buscarPorNomeComFeedback(termo);
        videosExibidos = (java.util.List<Video>) resultado[0];
        preencherTabela(videosExibidos);
        String feedback = (String) resultado[1];
        if (feedback != null) {
            javax.swing.JOptionPane.showMessageDialog(this, feedback,
                    "Busca", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        MainFrame.getInstancia().mostrarListas();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int opcao = javax.swing.JOptionPane.showConfirmDialog(
                this, "Deseja sair?", "Logout",
                javax.swing.JOptionPane.YES_NO_OPTION);
        if (opcao == javax.swing.JOptionPane.YES_OPTION) {
            UsuarioController.logout();
            MainFrame.getInstancia().mostrarLogin();
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        Video v = getVideoSelecionado();
        if (v == null) { mostrarAviso("Selecione um vídeo."); return; }
        MainFrame.getInstancia().mostrarDetalhes(v);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        Video v = getVideoSelecionado();
        if (v == null) { mostrarAviso("Selecione um vídeo."); return; }
        String msg = videoController.curtir(v);
        javax.swing.JOptionPane.showMessageDialog(this, msg, "Curtir",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
        atualizarCurtidasNaTabela(v);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        Video v = getVideoSelecionado();
        if (v == null) { mostrarAviso("Selecione um vídeo."); return; }
        String msg = videoController.descurtir(v);
        javax.swing.JOptionPane.showMessageDialog(this, msg, "Descurtir",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
        atualizarCurtidasNaTabela(v);
    }//GEN-LAST:event_jButton6ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
