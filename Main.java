import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner entrada = new Scanner(System.in);

    static ArrayList<Empresa> empresas = new ArrayList<>();
    static ArrayList<Candidato> candidatos = new ArrayList<>();
    static ArrayList<VagaEmprego> vagas = new ArrayList<>();
    static ArrayList<Candidatura> candidaturas = new ArrayList<>();

    public static String lerTexto(String mensagem) {

        String texto;

        do {
            System.out.print(mensagem);
            texto = entrada.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Este campo não pode ficar vazio!");
            }

        } while (texto.isEmpty());

        return texto;
    }

    public static int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);
            String valor = entrada.nextLine();

            try {
                return Integer.parseInt(valor);

            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido!");
            }
        }
    }
    
    public static double lerDouble(String mensagem) {

        while (true) {

            System.out.print(mensagem);
            String valor = entrada.nextLine().replace(",", ".");

            try {
                double numero = Double.parseDouble(valor);

                if (Double.isFinite(numero)) {
                    return numero;
                }

                System.out.println("Digite um valor válido!");

            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        }
    }

    // Método principal: controla o menu do sistema
    
    public static void main(String[] args) {

        int opcao;

        do {

            System.out.println("\n===== EMPREGA PERTO =====");
            System.out.println("1 - Cadastrar empresa");
            System.out.println("2 - Cadastrar candidato");
            System.out.println("3 - Publicar vaga");
            System.out.println("4 - Listar vagas");
            System.out.println("5 - Buscar vagas próximas");
            System.out.println("6 - Realizar candidatura");
            System.out.println("7 - Listar candidaturas");
            System.out.println("0 - Sair");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1:
                    cadastrarEmpresa();
                    break;

                case 2:
                    cadastrarCandidato();
                    break;

                case 3:
                    publicarVaga();
                    break;

                case 4:
                    listarVagas();
                    break;

                case 5:
                    buscarVagas();
                    break;

                case 6:
                    realizarCandidatura();
                    break;

                case 7:
                    listarCandidaturas();
                    break;

                case 0:
                    System.out.println("Encerrando o Emprega Perto...");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha de 0 a 7.");
            }

        } while (opcao != 0);

        entrada.close();
    }

    // Cadastra uma nova empresa
    
    public static void cadastrarEmpresa() {

        System.out.println("\n--- Cadastro de Empresa ---");

        String nome = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        String email = lerTexto("E-mail: ");
        String cnpj = lerTexto("CNPJ: ");
        String areaAtuacao = lerTexto("Área de atuação: ");

        Localizacao localizacao = cadastrarLocalizacao();

        Empresa empresa = new Empresa(
            nome,
            telefone,
            email,
            localizacao,
            cnpj,
            areaAtuacao
        );

        empresas.add(empresa);

        System.out.println("Empresa cadastrada com sucesso!");
    }

    // Cadastra um novo candidato
    
    public static void cadastrarCandidato() {

        System.out.println("\n--- Cadastro de Candidato ---");

        String nome = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        String email = lerTexto("E-mail: ");
        String profissao = lerTexto("Profissão: ");
        String experiencia = lerTexto("Experiência: ");
        String curriculo = lerTexto("Currículo: ");
        String formacao = lerTexto("Formação: ");

        Localizacao localizacao = cadastrarLocalizacao();

        Candidato candidato = new Candidato(
            nome,
            telefone,
            email,
            localizacao,
            profissao,
            experiencia,
            curriculo,
            formacao
        );

        candidatos.add(candidato);

        System.out.println("Candidato cadastrado com sucesso!");
    }

    // Recebe e cria os dados de localização
    
    public static Localizacao cadastrarLocalizacao() {

        System.out.println("\n--- Localização ---");

        String cep = lerTexto("CEP: ");
        String bairro = lerTexto("Bairro: ");
        String cidade = lerTexto("Cidade: ");
        String numero = lerTexto("Número: ");

        return new Localizacao(cep, bairro, cidade, numero);
    }

    // Publica uma vaga vinculada a uma empresa cadastrada
    
    public static void publicarVaga() {

        if (empresas.isEmpty()) {
            System.out.println("Cadastre uma empresa primeiro!");
            return;
        }

        System.out.println("\n--- Empresas cadastradas ---");

        for (int i = 0; i < empresas.size(); i++) {
            System.out.println(
                (i + 1) + " - " + empresas.get(i).getNome()
            );
        }

        int escolha;
        
        do {

            escolha = lerInteiro("Escolha a empresa: ");

            if (escolha < 1 || escolha > empresas.size()) {
                System.out.println("Empresa inexistente! Escolha novamente.");
            }

        } while (escolha < 1 || escolha > empresas.size());

        Empresa empresa = empresas.get(escolha - 1);

        String cargo = lerTexto("Cargo: ");

        double salario = lerDouble("Salário: ");

        while (salario < 0) {
            System.out.println("O salário não pode ser negativo!");
            salario = lerDouble("Digite o salário novamente: ");
        }

        String requisitos = lerTexto("Requisitos: ");
        String tipoContratacao = lerTexto("Tipo de contratação: ");

        VagaEmprego vaga = new VagaEmprego(
            cargo,
            salario,
            requisitos,
            tipoContratacao,
            empresa
        );

        vagas.add(vaga);

        System.out.println("Vaga publicada com sucesso!");
    }

    // Exibe todas as vagas cadastradas
    
    public static void listarVagas() {

        if (vagas.isEmpty()) {
            System.out.println("Nenhuma vaga cadastrada.");
            return;
        }

        System.out.println("\n--- Vagas disponíveis ---");

        for (int i = 0; i < vagas.size(); i++) {

            System.out.println("\nVaga " + (i + 1));

            vagas.get(i).publicarVagaEmprego();

            System.out.println("Localização:");
            vagas.get(i).getEmpresa().getLocalizacao().exibirEndereco();
        }
    }

    // Busca vagas comparando as localizações do candidato e das empresas
    
    public static void buscarVagas() {

        if (candidatos.isEmpty()) {
            System.out.println("Nenhum candidato cadastrado!");
            return;
        }

        if (vagas.isEmpty()) {
            System.out.println("Nenhuma vaga disponível!");
            return;
        }

        System.out.println("\n--- Candidatos cadastrados ---");

        for (int i = 0; i < candidatos.size(); i++) {
            System.out.println(
                (i + 1) + " - " + candidatos.get(i).getNome()
            );
        }

        int escolha;

        do {

            escolha = lerInteiro("Escolha o candidato: ");

            if (escolha < 1 || escolha > candidatos.size()) {
                System.out.println("Candidato inexistente! Escolha novamente.");
            }

        } while (escolha < 1 || escolha > candidatos.size());

        Candidato candidato = candidatos.get(escolha - 1);

        Localizacao localCandidato = candidato.getLocalizacao();

        int mesmoBairro = 0;
        int mesmaCidade = 0;
        int outraCidade = 0;

        System.out.println("\n--- Resultado da busca ---");

        for (VagaEmprego vaga : vagas) {

            Empresa empresa = vaga.getEmpresa();

            Localizacao localEmpresa = empresa.getLocalizacao();

            if (localCandidato.mesmoBairro(localEmpresa)) {

                mesmoBairro++;

                System.out.println("\n[NO SEU BAIRRO]");
                vaga.publicarVagaEmprego();

            } else if (localCandidato.mesmaCidade(localEmpresa)) {

                mesmaCidade++;

                System.out.println("\n[EM OUTRO BAIRRO DA SUA CIDADE]");
                vaga.publicarVagaEmprego();

                localEmpresa.exibirEndereco();

            } else {

                outraCidade++;

                System.out.println("\n[EM OUTRA CIDADE]");
                vaga.publicarVagaEmprego();

                localEmpresa.exibirEndereco();
            }
        }

        // Apresenta mensagens de acordo com os resultados
        
        if (mesmoBairro == 0 && mesmaCidade == 0 && outraCidade == 0) {

            System.out.println("Nenhuma vaga encontrada.");

        } else {

            if (mesmoBairro == 0) {
                System.out.println("\nNão encontramos vagas no seu bairro.");
            }

            if (mesmaCidade == 0) {
                System.out.println(
                    "Não encontramos vagas em outros bairros da sua cidade."
                );
            }

            if (outraCidade > 0) {
                System.out.println(
                    "Também encontramos vagas em outras cidades."
                );
            }
        }
    }

    public static boolean candidaturaExiste(
        Candidato candidato,
        VagaEmprego vaga
    ) {

        for (Candidatura candidatura : candidaturas) {

            if (candidatura.getCandidato() == candidato
                && candidatura.getVaga() == vaga) {

                return true;
            }
        }

        return false;
    }

    // Registra uma candidatura vinculando candidato e vaga
    
    public static void realizarCandidatura() {

        if (candidatos.isEmpty()) {
            System.out.println("Nenhum candidato cadastrado!");
            return;
        }

        if (vagas.isEmpty()) {
            System.out.println("Nenhuma vaga disponível!");
            return;
        }

        System.out.println("\n--- Escolha o candidato ---");

        for (int i = 0; i < candidatos.size(); i++) {
            System.out.println(
                (i + 1) + " - " + candidatos.get(i).getNome()
            );
        }

        int escolhaCandidato;

        do {

            escolhaCandidato = lerInteiro("Candidato: ");

            if (escolhaCandidato < 1
                || escolhaCandidato > candidatos.size()) {

                System.out.println("Candidato inexistente! Escolha novamente.");
            }

        } while (escolhaCandidato < 1
            || escolhaCandidato > candidatos.size());

        Candidato candidato = candidatos.get(escolhaCandidato - 1);

        System.out.println("\n--- Escolha a vaga ---");

        for (int i = 0; i < vagas.size(); i++) {

            System.out.println(
                (i + 1) + " - " + vagas.get(i).getCargo()
                + " | " + vagas.get(i).getEmpresa().getNome()
            );
        }

        int escolhaVaga;

        do {

            escolhaVaga = lerInteiro("Vaga: ");

            if (escolhaVaga < 1 || escolhaVaga > vagas.size()) {
                System.out.println("Vaga inexistente! Escolha novamente.");
            }

        } while (escolhaVaga < 1 || escolhaVaga > vagas.size());

        VagaEmprego vaga = vagas.get(escolhaVaga - 1);

        if (candidaturaExiste(candidato, vaga)) {

            System.out.println(
                "Este candidato já se candidatou a essa vaga!"
            );

            return;
        }

        Candidatura candidatura = new Candidatura(candidato, vaga);

        candidatura.enviarCandidatura();

        candidaturas.add(candidatura);
    }

    // Exibe todas as candidaturas realizadas
    
    public static void listarCandidaturas() {

        if (candidaturas.isEmpty()) {
            System.out.println("Nenhuma candidatura realizada.");
            return;
        }

        System.out.println("\n--- Candidaturas ---");

        for (Candidatura candidatura : candidaturas) {

            System.out.println(
                "\nCandidato: " + candidatura.getCandidato().getNome()
            );

            System.out.println(
                "Vaga: " + candidatura.getVaga().getCargo()
            );

            System.out.println(
                "Empresa: " + candidatura.getVaga().getEmpresa().getNome()
            );

            System.out.println(
                "Data: " + candidatura.getDataCandidatura()
            );

            candidatura.acompanharStatus();
        }
    }
}
