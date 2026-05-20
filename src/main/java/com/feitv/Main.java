package com.feitv;

import com.feitv.view.MainFrame;

/**
 * Classe principal da aplicação FEItv.
 *
 * <p>Ponto de entrada do sistema de streaming acadêmico FEItv.
 * Responsável por iniciar a interface gráfica na Event Dispatch Thread (EDT) do Swing,
 * garantindo thread-safety na inicialização da UI.</p>
 *
 * <p>Arquitetura utilizada: <strong>MVC (Model-View-Controller)</strong> com camada
 * <strong>DAO (Data Access Object)</strong> para separação das responsabilidades de persistência.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 */
public class Main {

    /**
     * Método de entrada da aplicação.
     *
     * <p>Inicializa o {@link MainFrame} dentro da Event Dispatch Thread do Swing
     * via {@link java.awt.EventQueue#invokeLater(Runnable)}, conforme recomendado
     * pelas boas práticas de programação Swing.</p>
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
