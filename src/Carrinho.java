
public class Carrinho {
    private double valorTotal;
    private int quantidadeItens;
    private DescontoStrategy estrategia;

    public Carrinho(double valorTotal, int quantidadeItens) {
        this.valorTotal = valorTotal;
        this.quantidadeItens = quantidadeItens;
    }

    public void setEstrategia(DescontoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void calcularPrecoFinal() {
        if (estrategia == null) {
            System.out.println("Nenhuma estratégia de desconto definida.");
            return;
        }

        double desconto = estrategia.calcularDesconto(valorTotal, quantidadeItens);
        double precoFinal = valorTotal - desconto;

        System.out.println("Valor original: R$ " + valorTotal);
        System.out.println("Desconto aplicado: R$ " + desconto);
        System.out.println("Valor final: R$ " + precoFinal);
        System.out.println("-------------------------------------");
    }
}
