/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.feitv.view;

/**
 * Frame principal da aplicação FEItv.
 *
 * <p>Gerencia a navegação entre as telas do sistema através do padrão de
 * substituição de painel ({@code jPanel1}). Mantém uma instância estática acessível
 * pelas telas-filhas via {@link #getInstancia()}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 */
public class MainFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(MainFrame.class.getName());

    /** Instância global para as telas-filhas navegarem. */
    private static MainFrame instancia;

    public static MainFrame getInstancia() { return instancia; }

    /**
     * Creates new form MainFrame
     */
    public MainFrame() {
        initComponents();
        instancia = this;
        mostrarLogin();
    }

    // ── Métodos de navegação ───────────────────────────────────────────────────

    /** Remove o conteúdo atual do jPanel1 e exibe o novo painel. */
    private void mostrarPainel(javax.swing.JPanel painel) {
        jPanel1.removeAll();
        jPanel1.setLayout(new java.awt.BorderLayout());
        jPanel1.add(painel, java.awt.BorderLayout.CENTER);
        jPanel1.revalidate();
        jPanel1.repaint();
        pack();
        setLocationRelativeTo(null);
    }

    public void mostrarLogin() {
        setTitle("FEItv – Login");
        mostrarPainel(new TelaLogin());
    }

    public void mostrarCadastro() {
        setTitle("FEItv – Criar Conta");
        mostrarPainel(new TelaCadastro());
    }

    public void mostrarPrincipal() {
        setTitle("FEItv – Principal");
        mostrarPainel(new TelaPrincipal());
    }

    public void mostrarListas() {
        setTitle("FEItv – Minhas Listas");
        mostrarPainel(new TelaListas());
    }

    public void mostrarDetalhes(com.feitv.model.Video video) {
        setTitle("FEItv – Detalhes: " + video.getTitulo());
        mostrarPainel(new TelaDetalhes(video));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
