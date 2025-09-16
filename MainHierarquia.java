public class MainHierarquia {
    public static void main(String[] args) {
        Gerente ger = new Gerente("Thiago", 8000, 800);
        Engenheiro eng = new Engenheiro("Rafael", 5790, "Banco de dados");
        Estagiario est = new Estagiario("Alexsander", 1250, 125);

        ger.exibirInformacoes();
        eng.exibirInformacoes();
        est.exibirInformacoes();
    }
}