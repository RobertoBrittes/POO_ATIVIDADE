public class IngressoPadrao extends Ingresso implements Imprimivel {

    public IngressoPadrao(int preco) {
        super(preco);
    }

    @Override
    public void imprimirLocalizacao() {}

    public void imprimirTaxa() {}

    public void imprimirPreco() {
        System.out.println("Preço: R$" + preco);
    }
}
