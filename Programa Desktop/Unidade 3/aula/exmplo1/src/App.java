import java.util.List;

import estudante.Estudantes;

public class App {
    public static void main(String[] args) {
        Estudantes maria = new Estudantes("1234", "maria", "maria@gmail.com", "Eletro");
        Estudantes joao = new Estudantes("4321", "joão", "joão@gmail.com", "Automação e Controle");
        Estudantes andreia = new Estudantes("223344", "andreia", "andreia@gmail.com", "Eletrônica");

        List<Estudantes> est = List.of(maria, joao, andreia);
        est.get(0).imprimirDados();
        est.get(1).imprimirDados();
        est.get(2).imprimirDados();
    }
}