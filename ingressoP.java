public class ingressoP extends Ingresso implements Imprimivel {

    public ingressoP(int preco) {
        super(preco);
    }

    @Override
    public void imprimirLocalizacao(){};
    public void imprimirTaxa(){};
    public void imprimirPreco(){
        System.out.println("Preço: " + preco);
    };
    
}
