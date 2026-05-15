package com.feitv.controller;

import com.feitv.model.ListaReproducao;
import com.feitv.model.Usuario;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;


public class ListaReproducaoController {

    public List<ListaReproducao> listarMinhasListas() {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null) return Collections.emptyList();
        try { return ListaReproducao.buscarPorUsuario(u.getId()); }
        catch (SQLException e) { return Collections.emptyList(); }
    }

    /** Cria nova lista. Retorna null se ok, ou mensagem de erro. */
    public String criar(String nome, String descricao) {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null)                  return "Faça login primeiro.";
        if (nome == null || nome.isBlank()) return "Nome é obrigatório.";
        try {
            ListaReproducao l = new ListaReproducao(0, nome.trim(), descricao, u.getId());
            return l.salvar() ? null : "Erro ao criar lista.";
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /** Edita lista existente. Retorna null se ok, ou mensagem de erro. */
    public String editar(ListaReproducao lista, String novoNome, String novaDesc) {
        if (novoNome == null || novoNome.isBlank()) return "Nome não pode ser vazio.";
        lista.setNome(novoNome.trim());
        lista.setDescricao(novaDesc);
        try { return lista.atualizar() ? null : "Erro ao editar."; }
        catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /** Exclui lista. Retorna null se ok, ou mensagem de erro. */
    public String excluir(ListaReproducao lista) {
        try { return lista.excluir() ? null : "Lista não encontrada."; }
        catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /** Adiciona vídeo à lista. Retorna null se ok, ou mensagem de erro. */
    public String adicionarVideo(ListaReproducao lista, int videoId) {
        try { return lista.adicionarVideo(videoId) ? null : "Vídeo já está na lista."; }
        catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /** Remove vídeo da lista. Retorna null se ok, ou mensagem de erro. */
    public String removerVideo(ListaReproducao lista, int videoId) {
        try { return lista.removerVideo(videoId) ? null : "Vídeo não encontrado."; }
        catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }
}
