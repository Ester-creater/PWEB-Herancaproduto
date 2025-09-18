public class Cd extends Produto{

    private String artista;
    private String gravadora;
    private String paisOrigem;

    public Cd(String descricao, String genero, double precoCusto, String artista, String gravadora, String paisOrigem) {
        super(descricao, genero, precoCusto);
        this.artista = artista;
        this.gravadora = gravadora;
        this.paisOrigem = paisOrigem;
    }

    @Override
    public void calcularPrecoVenda() {
        precoVenda = precoCusto + (precoCusto * .15);
    }

    @Override
    public void listarProduto() {
        super.listarProduto();
        System.out.println("Artista: " + artista);
        System.out.println("Gravadora: " + gravadora);
        System.out.println("País de Origem: " + paisOrigem);
    }
}
