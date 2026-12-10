package estudante;
import java.util.ArrayList;
import java.util.List;


public class ListaMutavel {
    public static void main(String[] args) {
        List<Estudantes> est = new ArrayList<>();
        est.add(new Estudantes("1234","Maria Antonia","mariaantonia@gmail.com","Sistemas para Internet"));

        System.out.println("Lista de Estudante: " + est.get(0).nome);


        est.add(new Estudantes("9876", "Joaquim Bento", "joaquimbento@gmail.com", "Engenharia"));

        System.out.println("O Tamanho do Array List de estudante: " + est.size());

        System.out.println("Lista de Estudante: " + est.get(1).nome);

        est.remove(0);

         System.out.println("Lista de Estudante: " + est.get(0).nome);
         
        est.add(new Estudantes("1234","Maria Antonia","mariaantonia@gmail.com","Sistemas para Internet"));

        System.out.println("Lista de Estudante: " + est.get(1).nome);
    }
}
