public class ProjetoLivraria {
    public static void main(String[] args) {
        Livro obj1 = new Livro();
        Livro obj2 = new Livro();
        
        obj1.titulo = "O Pistoleiro - Col. a Torre Negra Vol. 1";
        obj1.numeroPaginas = 224;
        obj1.anoPublicacao = 2004;
        obj1.preco = 89.90;
        
        obj2.titulo = "O Senhor dos Anéis";
        obj2.numeroPaginas = 1200;
        obj2.anoPublicacao = 1954;
        obj2.preco = 125.90;
        
        System.out.println("Título: " + obj1.titulo + " - Preço: " + obj1.preco);
        System.out.println("Título: " + obj2.titulo + " - Preço: " + obj2.preco);
        
        obj1.cadastrar();
        obj1.vender();
        System.out.println(obj1.trocar());
        System.out.println("Frete: R$ " + obj1.calcFrete("66097-055"));
    }
}
