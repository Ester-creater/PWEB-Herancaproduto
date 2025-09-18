public class Dvd extends  Produto{

    private String diretor;
    private String duracao;
    private String censura;


    public Dvd(String descricao, String genero, double precoCusto, String diretor, String duracao, String censura) {
        super(descricao, genero, precoCusto);
        this.diretor = diretor;
        this.duracao = duracao;
        this.censura = censura;
    }

    public void calcularPrecoVenda(double cotacaoDolar){
        precoVenda = precoVenda * cotacaoDolar;
    }

    @Override
    public void listarProduto() {
        super.listarProduto();
        System.out.println("Diretor: " + diretor);
        System.out.println("Duração: " + duracao);
        System.out.println("Censura: " + censura);
    }
}
