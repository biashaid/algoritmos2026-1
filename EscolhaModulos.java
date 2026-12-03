import java.util.Scanner; 

public class EscolhaModulos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] perguntas = {
            "Dificuldade para contratar e integrar?",
            "Avaliacao de desempenho manual?",
            "Falta de treinamento padronizado?",
            "Sem plano de carreira e sucessao?",
            "Sem indicadores para decidir?"
        };
        String[] modulos = {
            "Recruiting e Onboarding",
            "Performance & Goals",
            "Learning",
            "Succession & Development",
            "Workforce Analytics"
        };

        System.out.println("Modulo base: Employee Central");
        System.out.println("Responda 1 = sim, 0 = nao");

        int i = 0;
        int total = 1; // Employee Central ja conta
        while (i < perguntas.length) {
            System.out.println(perguntas[i]);
            int resposta = sc.nextInt();
            if (resposta == 1) {
                System.out.println("Recomendado: " + modulos[i]);
                total++;
            }
            i++;
        }
        System.out.println("Total de modulos recomendados: " + total);
    }
}
