package com.feitv.controller;

import com.feitv.model.Usuario;
import com.feitv.model.Video;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;


public class VideoController {

    public List<Video> buscarPorNome(String nome) {
        try {
            if (nome == null || nome.isBlank()) return Video.listarTodos();
            return Video.buscarPorNome(nome.trim());
        } catch (SQLException e) {
            System.err.println("Erro ao buscar: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<Video> listarTodos() {
        try { return Video.listarTodos(); }
        catch (SQLException e) { return Collections.emptyList(); }
    }

    /** Curtir um vídeo. Retorna mensagem de feedback para a View. */
    public String curtir(Video video) {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null) return "Faça login para curtir.";
        try {
            return video.curtir(u.getId()) ? "Curtido!" : "Você já curtiu este vídeo.";
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /** Descurtir um vídeo. Retorna mensagem de feedback para a View. */
    public String descurtir(Video video) {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null) return "Faça login para descurtir.";
        try {
            return video.descurtir(u.getId()) ? "Curtida removida." : "Você não curtiu este vídeo.";
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }
}
