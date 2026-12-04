import java.util.ArrayList;
import java.util.Scanner;
/**
 * ============================================================
 *  PROJETO A3 - Transformacao Digital de RH com SAP SuccessFactors
 *  Empresa do case: Grupo Integra (2.500 colaboradores)
 *  Grupo: Beatriz e Nicole
 * ============================================================
 *
 *  O que o programa faz:
 *  Ele e uma ferramenta de DIAGNOSTICO, usada na Fase 1 (Preparacao)
 *  do projeto. Faz perguntas sobre os problemas de RH da empresa e,
 *  a cada resposta "sim", recomenda o modulo do SAP SuccessFactors
 *  que resolve aquele problema.
 *
 *  Regras principais:
 *  - O Employee Central e SEMPRE recomendado, porque e a base unica
 *    de dados. Por isso o total comeca em 1.
 *  - Cada modulo recomendado aparece com a fase do roadmap em que entra.
 *  - O programa nao se conecta ao SuccessFactors: ele ajuda a decidir
 *    QUAIS modulos entram no projeto.
 */
public class EscolhaModulos {

    // ------------------------------------------------------------
    // CLASSE MODULO: guarda as informacoes de cada modulo do sistema
    // ------------------------------------------------------------
    static class Modulo {
        String nome;       // nome do modulo no SuccessFactors
        String pergunta;   // pergunta do diagnostico ligada a ele
        String problema;   // problema da empresa que ele resolve
        int fase;          // numero da fase no roadmap
        String nomeFase;   // nome da fase no roadmap

        Modulo(String nome, String pergunta, String problema, int fase, String nomeFase) {
            this.nome = nome;
            this.pergunta = pergunta;
            this.problema = problema;
            this.fase = fase;
            this.nomeFase = nomeFase;
        }
    }

    // ------------------------------------------------------------
    // DADOS DO PROGRAMA
    // ------------------------------------------------------------
    static Scanner sc = new Scanner(System.in);

    // O modulo base: entra sempre, nao depende de pergunta
    static Modulo base = new Modulo(
        "Employee Central",
        "",
        "Dados espalhados e desatualizados: cria a base unica de dados",
        2, "Fundacao");

    // Os modulos que dependem das respostas do diagnostico
    static Modulo[] modulos = {
        new Modulo("Recruiting e Onboarding",
            "A empresa tem dificuldade para contratar e integrar novos funcionarios?",
            "Contratacao lenta e integracao feita em papel",
            3, "Talentos"),
        new Modulo("Performance & Goals",
            "A avaliacao de desempenho ainda e feita de forma manual?",
            "Avaliacoes manuais, sem metas claras",
            4, "Desenvolvimento"),
        new Modulo("Learning",
            "Falta treinamento padronizado entre as unidades?",
            "Cada unidade treina de um jeito diferente",
            4, "Desenvolvimento"),
        new Modulo("Succession & Development",
            "A empresa nao tem plano de carreira e sucessao?",
            "Risco de perder talentos sem plano de carreira",
            4, "Desenvolvimento"),
        new Modulo("Workforce Analytics",
            "Faltam indicadores para tomar decisoes sobre pessoas?",
            "RH sem indicadores, so reage aos problemas",
            5, "Analytics e IA")
    };

    // As 6 fases do roadmap do projeto
    static String[] roadmap = {
        "Fase 1 - Preparacao: diagnostico, escopo, equipe e governanca",
        "Fase 2 - Fundacao: Employee Central, migracao e limpeza dos dados",
        "Fase 3 - Talentos: Recruiting e Onboarding",
        "Fase 4 - Desenvolvimento: Learning, Performance & Goals e Succession",
        "Fase 5 - Analytics e IA: Workforce Analytics e recursos de IA",
        "Fase 6 - Evolucao: suporte, melhoria continua e modulos opcionais"
    };

    // ------------------------------------------------------------
    // MENU PRINCIPAL
    // ------------------------------------------------------------
    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n==============================================");
            System.out.println("  DIAGNOSTICO DE RH - SAP SUCCESSFACTORS");
            System.out.println("==============================================");
            System.out.println("1 - Fazer o diagnostico da empresa");
            System.out.println("2 - Ver os modulos disponiveis");
            System.out.println("3 - Ver o roadmap de implantacao");
            System.out.println("0 - Sair");
            opcao = lerNumero("Escolha uma opcao: ", 0, 3);

            switch (opcao) {
                case 1: fazerDiagnostico(); break;
                case 2: mostrarModulos();   break;
                case 3: mostrarRoadmap();   break;
                case 0: System.out.println("Encerrando o programa. Obrigada!"); break;
            }
        } while (opcao != 0);
    }

    // ------------------------------------------------------------
    // OPCAO 1: O DIAGNOSTICO (a parte principal do programa)
    // ------------------------------------------------------------
    static void fazerDiagnostico() {
        System.out.println("\n--- Dados da empresa ---");
        String empresa = lerTexto("Nome da empresa: ");
        int colaboradores = lerNumero("Numero de colaboradores: ", 1, 1000000);

        System.out.println("\n--- Perguntas do diagnostico ---");
        System.out.println("Responda 1 para SIM e 0 para NAO.\n");

        ArrayList<Modulo> recomendados = new ArrayList<>();
        recomendados.add(base); // Employee Central entra sempre

        int i = 0;
        int total = 1; // comeca em 1 porque o Employee Central ja conta
        while (i < modulos.length) {
            int resposta = lerNumero((i + 1) + ") " + modulos[i].pergunta + " ", 0, 1);
            if (resposta == 1) {
                recomendados.add(modulos[i]);
                total++;
            }
            i++;
        }

        gerarRelatorio(empresa, colaboradores, recomendados, total);
    }

    // ------------------------------------------------------------
    // RELATORIO FINAL DO DIAGNOSTICO
    // ------------------------------------------------------------
    static void gerarRelatorio(String empresa, int colaboradores,
                               ArrayList<Modulo> recomendados, int total) {
        int totalPossivel = modulos.length + 1; // 5 modulos + Employee Central
        int cobertura = total * 100 / totalPossivel;

        System.out.println("\n==============================================");
        System.out.println("  RELATORIO DO DIAGNOSTICO");
        System.out.println("==============================================");
        System.out.println("Empresa: " + empresa);
        System.out.println("Colaboradores: " + colaboradores);
        System.out.println("Porte da empresa: " + classificarPorte(colaboradores));

        // Mostra os modulos agrupados por fase, na ordem do roadmap
        System.out.println("Modulos recomendados, na ordem de implantacao:");
        for (int fase = 2; fase <= 5; fase++) {
            for (Modulo m : recomendados) {
                if (m.fase == fase) {
                    System.out.println("  [Fase " + m.fase + " - " + m.nomeFase + "] " + m.nome);
                    System.out.println("      Resolve: " + m.problema);
                }
            }
        }

        System.out.println("\nTotal de modulos recomendados: " + total + " de " + totalPossivel);
        System.out.println("Cobertura da solucao: " + cobertura + "%");
        System.out.println("Conclusao: " + avaliarProjeto(total, totalPossivel));
        System.out.println("\nLembrete: a implantacao sempre comeca pelo Employee Central,");
        System.out.println("porque todos os outros modulos usam a mesma base de dados.");
    }

    // Classifica a empresa pelo numero de colaboradores
    static String classificarPorte(int colaboradores) {
        if (colaboradores < 100) {
            return "pequena";
        } else if (colaboradores < 1000) {
            return "media";
        } else {
            return "grande";
        }
    }

    // Diz o tamanho do projeto conforme o total de modulos
    static String avaliarProjeto(int total, int totalPossivel) {
        if (total == 1) {
            return "a empresa precisa apenas da base de dados (Employee Central).";
        } else if (total <= 3) {
            return "projeto de porte medio, com poucas fases.";
        } else if (total < totalPossivel) {
            return "projeto grande: implantar por fases, seguindo o roadmap.";
        } else {
            return "projeto completo: seguir todas as fases do roadmap.";
        }
    }

    // ------------------------------------------------------------
    // OPCAO 2: LISTA DE MODULOS
    // ------------------------------------------------------------
    static void mostrarModulos() {
        System.out.println("\n--- Modulos do SAP SuccessFactors no projeto ---");
        System.out.println("* " + base.nome + " (sempre incluido) - " + base.problema);
        for (Modulo m : modulos) {
            System.out.println("* " + m.nome + " - " + m.problema);
        }
    }

    // ------------------------------------------------------------
    // OPCAO 3: ROADMAP
    // ------------------------------------------------------------
    static void mostrarRoadmap() {
        System.out.println("\n--- Roadmap de implantacao ---");
        for (String fase : roadmap) {
            System.out.println("* " + fase);
        }
        System.out.println("Cada fase so termina quando atinge o seu marco de go-live.");
    }

    // ------------------------------------------------------------
    // FUNCOES DE LEITURA (validam o que o usuario digita)
    // ------------------------------------------------------------

    // Le um numero inteiro entre min e max. Se for invalido, pergunta de novo.
    static int lerNumero(String mensagem, int min, int max) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine().trim();
            try {
                int numero = Integer.parseInt(entrada);
                if (numero >= min && numero <= max) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                // nao era um numero: cai na mensagem de erro abaixo
            }
            System.out.println("Valor invalido. Digite um numero entre " + min + " e " + max + ".");
        }
    }

    // Le um texto que nao pode ficar vazio
    static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este campo nao pode ficar vazio.");
        }
    }
}
