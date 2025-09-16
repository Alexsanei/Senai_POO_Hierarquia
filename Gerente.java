public class Gerente extends Funcionario {
    double bonus;

    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Cargo: Gerente");
        super.exibirInformacoes(); // Herança da classe mãe
        System.out.println("Bônus: R$" + bonus); // Para exibir o valor do bonus no salario
        System.out.println("Salário Total: R$" + (salario + bonus)); // Exibir o valor do salario, apresentando o valor final acrescentando o bonus
        System.out.println("------------------------------");
    }
}