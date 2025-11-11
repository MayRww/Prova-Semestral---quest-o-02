
public class DescontoValorFixo implements DescontoStrategy {
    private double valorDesconto;

    public DescontoValorFixo(double valorDesconto) {
        this.valorDesconto = valorDesconto;
    }

    @Override
    public double calcularDesconto(double valorTotal, int quantidadeItens) {
        return valorDesconto <= valorTotal ? valorDesconto : valorTotal;
    }
}
