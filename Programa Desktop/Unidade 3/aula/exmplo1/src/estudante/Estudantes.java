package estudante;

public class Estudantes {
    String matricula;
    String nome;
    String email;
    String curso;

    public Estudantes(String matricula, String nome, String email, String curso) {
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.curso = curso;
    }

    public void imprimirDados() {
        System.out.println("Nome: " + nome + " - " + "Curso: " + curso);
    }
}