
public class DescontoPercentual implements DescontoStrategy {
    private double percentual;

    public DescontoPercentual(double percentual) {
        this.percentual = percentual;
    }

    @Override
    public double calcularDesconto(double valorTotal, int quantidadeItens) {
        return valorTotal * (percentual / 100);
    }
}
