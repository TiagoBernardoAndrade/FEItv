package com.feitv.view;

import com.feitv.controller.VideoController;
import com.feitv.model.Video;

/**
 * Tela de detalhes de um vídeo selecionado.
 *
 * <p>Exibe todas as informações de um {@link com.feitv.model.Video}, incluindo
 * atributos específicos de {@link com.feitv.model.Filme} ou {@link com.feitv.model.Serie},
 * obtidos via {@link com.feitv.controller.VideoController#getDetalhesEspecificos(com.feitv.model.Video)}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 */
public class TelaDetalhes extends javax.swing.JPanel {

    private final VideoController videoController = new VideoController();
    private final Video video;

    public TelaDetalhes(Video video) {
        this.video = video;
        initComponents();
        preencherDados();
    }

    // ── Apenas exibição ───────────────────────────────────────────────────────

    private void preencherDados() {
        jLabel1.setText("Título: " + video.getTitulo());

        jTextArea1.setText(video.getDescricao() != null ? video.getDescricao() : "Sem descrição.");
        jTextArea1.setWrapStyleWord(true);
        jTextArea1.setLineWrap(true);
        jTextArea1.setEditable(false);

        jLabel3.setText("Tipo: "              + video.getTipo());
        jLabel4.setText("Gênero: "            + video.getGenero());
        jLabel5.setText("Ano de lançamento: " + video.getAnoLancamento());
        jLabel6.setText("Curtidas: "          + video.getCurtidas());

        // Dados específicos delegados ao Controller
        String[] extras = videoController.getDetalhesEspecificos(video);
        jLabel7.setText(extras[0]);
        jLabel8.setText(extras[1]);
        jLabel9.setText(extras[2]);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1     = new javax.swing.JLabel();
        jLabel3     = new javax.swing.JLabel();
        jLabel4     = new javax.swing.JLabel();
        jLabel5     = new javax.swing.JLabel();
        jLabel6     = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1  = new javax.swing.JTextArea();
        jLabel7     = new javax.swing.JLabel();
        jLabel8     = new javax.swing.JLabel();
        jLabel9     = new javax.swing.JLabel();
        jButton2    = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel1.setText("jLabel1");
        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 12));
        jLabel3.setText("jLabel1");
        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 12));
        jLabel4.setText("jLabel1");
        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 12));
        jLabel5.setText("jLabel1");
        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 12));
        jLabel6.setText("jLabel1");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);
        jScrollPane1.setViewportView(jScrollPane2);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 12));
        jLabel7.setText("jLabel1");
        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 12));
        jLabel8.setText("jLabel1");
        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 12));
        jLabel9.setText("jLabel1");

        jButton2.setText("Fechar");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 379, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(28, 28, 28)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addContainerGap(20, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        MainFrame.getInstancia().mostrarPrincipal();
    }//GEN-LAST:event_jButton2ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
