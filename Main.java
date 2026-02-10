public class Main {
    public static void main(String[] args) {

        Produto produto = new Produto();
        produto.setNome("Celular");
        produto.setPreco(2000.00);

        produto.aplicarDesconto(15);

        System.out.println("Nome do produto: " + produto.getNome());
        System.out.println("Preço final: " + produto.getPreco());
    }
}