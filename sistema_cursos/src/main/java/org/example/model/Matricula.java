package org.example.model;

import java.time.LocalDate;

public class Matricula {

    private int aluno_id;
    private int curso_id;
    private LocalDate data_matricula;

    public Matricula (int aluno_id, int curso_id, LocalDate data_matricula) {
        this.aluno_id = aluno_id;
        this.curso_id = curso_id;
        this.data_matricula = data_matricula;
    }

    public int getAluno_id() {
        return aluno_id;
    }

    public int getCurso_id() {
        return curso_id;
    }

    public LocalDate getData_matricula() {
        return data_matricula;
    }

    public void setAluno_id(int aluno_id) {
        this.aluno_id = aluno_id;
    }

    public void setCurso_id(int curso_id) {
        this.curso_id = curso_id;
    }

    public void setData_matricula(LocalDate data_matricula) {
        this.data_matricula = data_matricula;
    }
}
