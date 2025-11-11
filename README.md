Questão 02 Sistema de Descontos

um sistema de descontos para uma plataforma de e-commerce que precisa aplicar diferentes regras de promoção, dependendo do tipo de campanha ativa.  
Algumas promoções aplicam um desconto percentual, outras oferecem um valor fixo, e há também aquelas que variam conforme a quantidade de itens no carrinho.

Justificativa
Eu escolhi aplicar o padrão de projeto Strategy porque ele permite trocar dinamicamente as regras de cálculo de desconto sem precisar alterar o código principal do sistema, garantindo baixo acoplamento e flexibilidade.
ele resolve diretamente o problema proposto: há várias formas possíveis de calcular descontos, e o sistema precisa alternar entre elas de forma simples.  
Dessa forma, se futuramente surgirem novas promoções (por exemplo, desconto para clientes VIP ou queima de estoque fogão na promoção... 
então é só criar novas classes que implementem a interface, sem alterar o restante do sistema.  
este também segue o princípio Aberto/Fechado e mantém o sistema mais coeso e fácil de expandir

exemplo de implemetação

Interface base para as estratégias de desconto
public interface DescontoStrategy {
    double calcularDesconto(double valorTotal, int quantidadeItens);
}

Estratégia 1: desconto percentual
public class DescontoPercentual implements DescontoStrategy {
    private double percentual;

    public DescontoPercentual(double percentual) {
        this.percentual = percentual;
    }

    public double calcularDesconto(double valorTotal, int quantidadeItens) {
        return valorTotal * (percentual / 100);
    }
}

Estratégia 2: desconto fixo
public class DescontoValorFixo implements DescontoStrategy {
    private double valorDesconto;

    public DescontoValorFixo(double valorDesconto) {
        this.valorDesconto = valorDesconto;
    }

    public double calcularDesconto(double valorTotal, int quantidadeItens) {
        return Math.min(valorDesconto, valorTotal);
    }
}
 Estratégia 3: desconto baseado na quantidade de itens
public class DescontoPorQuantidade implements DescontoStrategy {
    public double calcularDesconto(double valorTotal, int quantidadeItens) {
        if (quantidadeItens >= 10) return valorTotal * 0.15; // 15%
        else if (quantidadeItens >= 5) return valorTotal * 0.10; // 10%
        else return valorTotal * 0.05; // 5%
    }
}

Classe de contexto que usa a estratégia de desconto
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
        System.out.println("----------------------------------");
    }
}

Main
public class Main {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho(1000.0, 8);

        // Estratégia 1: desconto percentual
        carrinho.setEstrategia(new DescontoPercentual(10));
        carrinho.calcularPrecoFinal();

        // Estratégia 2: desconto fixo
        carrinho.setEstrategia(new DescontoValorFixo(150));
        carrinho.calcularPrecoFinal();

        // Estratégia 3: desconto por quantidade
        carrinho.setEstrategia(new DescontoPorQuantidade());
        carrinho.calcularPrecoFinal();
    }
}
