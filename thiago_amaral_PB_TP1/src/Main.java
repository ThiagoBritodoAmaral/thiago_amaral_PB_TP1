//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int matricula = 20260145;
        boolean cadastroAtivo = true;
        boolean temAtraso = false;
        int emprestimosAtuais = 1;
        int limiteMaximo = 2;

        int codigoPatrimonio = 1042;
        boolean equipamentoDisponivel = true;
        int prazoDiasCorridos = 7;

        System.out.println("=== CampusLab - Teste Inicial de Solicitação ===");
        System.out.println("Matrícula: " + matricula + " | Patrimônio: " + codigoPatrimonio);

        if (!cadastroAtivo) {
            System.out.println("Bloqueado: cadastro do solicitante está inativo.");
        } else if (temAtraso) {
            System.out.println("Bloqueado: solicitante possui empréstimo em atraso.");
        } else if (emprestimosAtuais >= limiteMaximo) {
            System.out.println("Bloqueado: limite máximo de 2 empréstimos simultâneos atingido.");
        } else if (!equipamentoDisponivel) {
            System.out.println("Bloqueado: equipamento não está disponível.");
        } else {
            int vagasRestantes = limiteMaximo - emprestimosAtuais - 1;
            System.out.println("Aprovado para reserva inicial.");
            System.out.println("Prazo máximo após retirada: " + prazoDiasCorridos + " dias corridos.");
            System.out.println("Vagas restantes após esta solicitação: " + vagasRestantes);
        }
    }
}