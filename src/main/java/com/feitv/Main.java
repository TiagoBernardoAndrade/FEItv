package com.feitv;

import com.feitv.view.MainFrame;

/**
 * Ponto de entrada da aplicação FEItv.
 * Inicia o MainFrame na Event Dispatch Thread do Swing.
 */
public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
