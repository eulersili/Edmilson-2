package Model;

public class Estudante {
    private String nome;
    private int idade;
    private String curso;
    private String disciplina;
    private String turma;
    private double notaFinal;

    public Estudante(String nome, int idade, String curso, String disciplina, String turma, double notaFinal) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.disciplina = disciplina;
        this.turma = turma;
        this.notaFinal = notaFinal;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public String getTurma() { return turma; }
    public void setTurma(String turma) { this.turma = turma; }

    public double getNotaFinal() { return notaFinal; }
    public void setNotaFinal(double notaFinal) { this.notaFinal = notaFinal; }

    public String getStatus() {
        return notaFinal >= 14 ? "Aprovado" : "Reprovado";
    }
}
