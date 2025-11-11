
public class DescontoPorQuantidade implements DescontoStrategy {
    @Override
    public double calcularDesconto(double valorTotal, int quantidadeItens) {
        if (quantidadeItens >= 10) return valorTotal * 0.15; 
        if (quantidadeItens >= 5) return valorTotal * 0.10;  
        return valorTotal * 0.05; 
}
}