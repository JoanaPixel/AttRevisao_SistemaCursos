package org.example.dao;

import org.example.model.Aluno;
import org.example.model.Curso;
import org.example.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CursoDAO {

    public void cadastrarCurso(Curso curso) {
        String sql = "INSERT INTO curso (nome, descricao) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt =  conn.prepareStatement(sql)) {

            stmt.setString(1, curso.getNome());
            stmt.setString(2, curso.getDescricao());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
