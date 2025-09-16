public class Engenheiro extends Funcionario {
    String areaDeAtuacao;

    public Engenheiro(String nome, double salario, String especialidade) {
        super(nome, salario);
        this.areaDeAtuacao = especialidade;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Cargo: Engenheiro");
        super.exibirInformacoes(); // Herança da classe mãe
        System.out.println("Especialidade: " + areaDeAtuacao); // Exibe a especialidade do engenheiro
        System.out.println("------------------------------");
    }
}