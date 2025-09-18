public class TestProduto {
    public static void main(String[] args) {

        System.out.println("PRODUTOS");

        Livro livro = new Livro("Dom Casmurro","Romance",42.00, "Machado de Assis", "Seguinte","4");

        Cd cd = new Cd("Balão Mágico","Infantil",12.00,"Patati e Patata","sbt","Brasil");

        Dvd dvd = new Dvd("Chiquititas","Juvenil",20.00,"Fábio de melo","45min","NÂO");

        System.out.println("COMPRA DE ESTOQUE");
        livro.comprar(10);
        cd.comprar(6);
        dvd.comprar(78);

        System.out.println("LISTA DE PRODUTOS");
        livro.listarProduto();
        cd.listarProduto();
        dvd.listarProduto();

        System.out.println("VENDAS");
        livro.vender(3);
        cd.vender(2);
        dvd.vender(14);

        System.out.println("PREÇO DO DVD COM A COTAÇÂO DO DÓLAR");
        dvd.calcularPrecoVenda(5.0);
        dvd.listarProduto();




    }
}
