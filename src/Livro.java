public class Livro extends Produto {

    private String autor;
    private String editora;
    private String edicao;

    public Livro(String descricao, String genero, double precoCusto, String autor, String editora, String edicao) {
        super(descricao, genero, precoCusto);
        this.autor = autor;
        this.editora = editora;
        this.edicao = edicao;
    }


    @Override
    public void listarProduto() {
        super.listarProduto();
        System.out.println("Autor: " + autor);
        System.out.println("Editora: " + editora);
        System.out.println("Edição: " + edicao);
    }
}
