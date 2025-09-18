public class Produto {

    protected String descricao;
    protected String genero;
    protected int  estoqueDisponivel;
    protected double precoCusto;
    protected double precoVenda;

    public Produto(String descricao, String genero, double precoCusto){
        this.descricao = descricao;
        this.genero = genero;
        this.estoqueDisponivel = 0;
        this.precoCusto = precoCusto;
        calcularPrecoVenda();
    }

    public void comprar(int quantidade){

        estoqueDisponivel += quantidade;
        System.out.println("Compra realizada com sucesso! estoque atual: " + estoqueDisponivel);
    }

    public void vender(int quantidade){
        if (quantidade <= estoqueDisponivel){
            estoqueDisponivel -= quantidade;
            System.out.println("Venda realizada com sucesso! estoque atual: " + estoqueDisponivel);
        }
        else {
            System.out.println("Estoque insuficiente! Estoque disponível: " + estoqueDisponivel);
        }
    }

    public void calcularPrecoVenda(){

        precoVenda = precoCusto + (precoCusto * 0.1);

    }

    public void listarProduto(){

        System.out.println(" PRODUTO: ");
        System.out.println("Descrição: " + descricao);
        System.out.println("Gênero: " + genero);
        System.out.println("Estoque: " + estoqueDisponivel);
        System.out.println(" Preço custo: R$ " + precoCusto);
        System.out.println(" Preço Venda: R$ " + precoVenda);

    }









}
