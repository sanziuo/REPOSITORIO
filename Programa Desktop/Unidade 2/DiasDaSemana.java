/**
 * Programa que define um enum para os dias da semana
 * e imprime todos os valores usando um laço.
 */
public class DiasDaSemana {

    // Enum com os dias da semana, cada um com seu nome em português
    // e a indicação se é dia útil ou fim de semana
    enum DiaSemana {
        DOMINGO("Domingo", false),
        SEGUNDA("Segunda-feira", true),
        TERCA("Terça-feira", true),
        QUARTA("Quarta-feira", true),
        QUINTA("Quinta-feira", true),
        SEXTA("Sexta-feira", true),
        SABADO("Sábado", false);

        private final String nome;
        private final boolean diaUtil;

        // Construtor do enum (sempre privado)
        DiaSemana(String nome, boolean diaUtil) {
            this.nome = nome;
            this.diaUtil = diaUtil;
        }

        public String getNome() {
            return nome;
        }

        public boolean isDiaUtil() {
            return diaUtil;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Dias da Semana ===");

        // Laço for-each percorrendo todos os valores do enum com values()
        for (DiaSemana dia : DiaSemana.values()) {
            String tipo = dia.isDiaUtil() ? "Dia útil" : "Fim de semana";
            System.out.printf("%d - %-8s | %-14s | %s%n",
                    dia.ordinal() + 1,  // posição do valor no enum
                    dia,                // nome da constante
                    dia.getNome(),      // nome por extenso
                    tipo);
        }
    }
}
