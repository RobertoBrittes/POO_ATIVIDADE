public class IngressoVip extends Ingresso implements Imprimivel {

    private int taxaVip;

    public IngressoVip(int preco, int taxaVip) {
        super(preco);
        this.taxaVip = taxaVip;
    }

    public int getTaxaVip() {
        return taxaVip;
    }

    public void setTaxaVip(int taxaVip) {
        this.taxaVip = taxaVip;
    }

    @Override
    public void imprimirLocalizacao() {}

    public void imprimirTaxa() {
        System.out.println("Taxa Vip: R$" + taxaVip);
    }

    public void imprimirPreco() {
        System.out.println("Preço: R$" + preco);
    }
}
