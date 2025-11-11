
public class Main {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho(1000.0, 8);

        //  diferentes estratégias de desconto
        carrinho.setEstrategia(new DescontoPercentual(10)); // 10% de desconto
        carrinho.calcularPrecoFinal();

        carrinho.setEstrategia(new DescontoValorFixo(150)); // R$150 de desconto
        carrinho.calcularPrecoFinal();

        carrinho.setEstrategia(new DescontoPorQuantidade()); // Desconto p/ qtdade
        carrinho.calcularPrecoFinal();
    }
}
