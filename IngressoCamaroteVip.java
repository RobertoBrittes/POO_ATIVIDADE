public class IngressoCamaroteVip extends Ingresso implements Imprimivel {
    private String localizacao;
    private int taxaVip;

    public IngressoCamaroteVip(int preco, int taxaVip, String localizacao) {
        super(preco);
        this.localizacao = localizacao;
        this.taxaVip = taxaVip;
    }
    
    @Override
    public void imprimirLocalizacao() {
        System.out.println("Localização: " + localizacao);
    }
    @Override
    public void imprimirTaxa() {
        System.out.println("Taxa Vip: R$" + taxaVip);
    }
    @Override
    public void imprimirPreco() {
        System.out.println("Preço Total: R$" + (preco + taxaVip));
    }
}