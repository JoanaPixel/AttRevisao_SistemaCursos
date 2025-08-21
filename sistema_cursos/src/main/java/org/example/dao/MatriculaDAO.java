package org.example.dao;

import org.example.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class MatriculaDAO {

    public void matricularAlunoEmCurso(int aluno_id, int curso_id) {
        String sql = "INSERT INTO matricula (aluno_id, curso_id, data_matricula) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, aluno_id);
            stmt.setInt(2, curso_id);
            stmt.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

