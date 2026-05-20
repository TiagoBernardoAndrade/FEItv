package com.feitv.view;

import com.feitv.controller.ListaReproducaoController;
import com.feitv.model.ListaReproducao;
import com.feitv.model.Video;

import java.util.List;
import javax.swing.DefaultListModel;

/**
 * Tela de gerenciamento das listas de reprodução do usuário.
 *
 * <p>Permite criar, editar, excluir listas e adicionar ou remover vídeos delas.
 * Toda lógica de negócio é delegada ao {@link com.feitv.controller.ListaReproducaoController}.
 * A View apenas captura eventos e exibe os resultados retornados pelo Controller.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 */
public class TelaListas extends javax.swing.JPanel {

    private final ListaReproducaoController listaController = new ListaReproducaoController();
    private List<ListaReproducao> listas;

    public TelaListas() {
        initComponents();
        jList2.setModel(new DefaultListModel<>());
        configurarListeners();
        carregarListas();
    }

    // ── Apenas exibição ───────────────────────────────────────────────────────

    private void configurarListeners() {
        jList1.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) exibirVideosDaLista();
        });
    }

    private void carregarListas() {
        listas = listaController.listarMinhasListas();
        DefaultListModel<String> modelo = new DefaultListModel<>();
        for (ListaReproducao l : listas) modelo.addElement(l.getNome());
        jList1.setModel(modelo);
    }

    private ListaReproducao getListaSelecionada() {
        int idx = jList1.getSelectedIndex();
        if (idx < 0 || listas == null || idx >= listas.size()) return null;
        return listas.get(idx);
    }

    private Video getVideoSelecionado() {
        int idx = jList2.getSelectedIndex();
        ListaReproducao lista = getListaSelecionada();
        if (lista == null || idx < 0 || idx >= lista.getVideos().size()) return null;
        return lista.getVideos().get(idx);
    }

    private void exibirVideosDaLista() {
        ListaReproducao lista = getListaSelecionada();
        DefaultListModel<String> modelo = new DefaultListModel<>();
        if (lista != null) {
            for (Video v : lista.getVideos())
                modelo.addElement(v.getTitulo() + " (" + v.getTipo() + ")");
        }
        jList2.setModel(modelo);
    }

    private void mostrarErro(String msg) {
        javax.swing.JOptionPane.showMessageDialog(this, msg, "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarAviso(String msg) {
        javax.swing.JOptionPane.showMessageDialog(this, msg, "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel1.setText("Minha Listas");

        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton6.setText("Fechar");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton1.setText("Nova");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton2.setText("Editar");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton3.setText("Excluir");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel2.setText("Vídeos da Lista");

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton4.setText("Adicionar vídeo");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton5.setText("Remover Vídeo");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jList2.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(jList2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(161, 161, 161)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jLabel2))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane2))))
                    .addComponent(jButton6, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 262, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3)
                    .addComponent(jButton4)
                    .addComponent(jButton5))
                .addGap(18, 18, 18)
                .addComponent(jButton6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        MainFrame.getInstancia().mostrarPrincipal();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String nome = javax.swing.JOptionPane.showInputDialog(this, "Nome da nova lista:");
        if (nome == null || nome.isBlank()) return;
        String desc = javax.swing.JOptionPane.showInputDialog(this, "Descrição (opcional):");
        String erro = listaController.criar(nome, desc == null ? "" : desc);
        if (erro != null) mostrarErro(erro);
        carregarListas();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        ListaReproducao lista = getListaSelecionada();
        if (lista == null) { mostrarAviso("Selecione uma lista."); return; }
        String novoNome = (String) javax.swing.JOptionPane.showInputDialog(
                this, "Novo nome:", "Editar Lista",
                javax.swing.JOptionPane.PLAIN_MESSAGE, null, null, lista.getNome());
        if (novoNome == null) return;
        String novaDesc = (String) javax.swing.JOptionPane.showInputDialog(
                this, "Nova descrição:", "Editar Lista",
                javax.swing.JOptionPane.PLAIN_MESSAGE, null, null, lista.getDescricao());
        String erro = listaController.editar(lista, novoNome, novaDesc == null ? "" : novaDesc);
        if (erro != null) mostrarErro(erro);
        carregarListas();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        ListaReproducao lista = getListaSelecionada();
        if (lista == null) { mostrarAviso("Selecione uma lista."); return; }
        int conf = javax.swing.JOptionPane.showConfirmDialog(
                this, "Excluir a lista \"" + lista.getNome() + "\"?", "Confirmar",
                javax.swing.JOptionPane.YES_NO_OPTION);
        if (conf != javax.swing.JOptionPane.YES_OPTION) return;
        String erro = listaController.excluir(lista);
        if (erro != null) mostrarErro(erro);
        carregarListas();
        jList2.setModel(new DefaultListModel<>());
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        ListaReproducao lista = getListaSelecionada();
        if (lista == null) { mostrarAviso("Selecione uma lista."); return; }
        String termo = javax.swing.JOptionPane.showInputDialog(this, "Nome do vídeo para buscar:");
        if (termo == null || termo.isBlank()) return;
        // Controller monta as opções de exibição e a lista associada
        Object[] opcoesDados = listaController.prepararOpcoesVideo(termo);
        String[] opcoes = (String[]) opcoesDados[0];
        if (opcoes == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Nenhum vídeo encontrado.", "Busca",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        @SuppressWarnings("unchecked")
        List<Video> resultados = (List<Video>) opcoesDados[1];
        String escolha = (String) javax.swing.JOptionPane.showInputDialog(
                this, "Selecione o vídeo:", "Adicionar Vídeo",
                javax.swing.JOptionPane.PLAIN_MESSAGE, null, opcoes, opcoes[0]);
        if (escolha == null) return;
        int idx = java.util.Arrays.asList(opcoes).indexOf(escolha);
        // Controller adiciona e recarrega os vídeos
        String erro = listaController.adicionarVideo(lista, resultados.get(idx).getId());
        if (erro != null) mostrarErro(erro);
        else exibirVideosDaLista();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        ListaReproducao lista = getListaSelecionada();
        Video video = getVideoSelecionado();
        if (lista == null || video == null) {
            mostrarAviso("Selecione uma lista e um vídeo.");
            return;
        }
        // Controller remove e recarrega os vídeos
        String erro = listaController.removerVideo(lista, video.getId());
        if (erro != null) mostrarErro(erro);
        else exibirVideosDaLista();
    }//GEN-LAST:event_jButton5ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JList<String> jList1;
    private javax.swing.JList<String> jList2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
