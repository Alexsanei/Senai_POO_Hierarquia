public class Estagiario extends Funcionario {
    double desconto;

    public Estagiario(String nome, double salario, double desconto) {
        super(nome, salario);
        this.desconto = desconto;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Cargo: Estagiário");
        super.exibirInformacoes(); // Herança da classe mãe
        System.out.println("Desconto: R$" + desconto); // Para exibir o valor do desconto no salario
        System.out.println("Salário Líquido: R$" + (salario - desconto)); // Exibir o valor do salario, apresentando o valor final subtraindo o desconto
        System.out.println("------------------------------");
    }
}