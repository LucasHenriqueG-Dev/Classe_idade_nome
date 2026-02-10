public class MainLivro {
    public static void main(String[] args) {

        Livro livro = new Livro();
        livro.setTitulo("O Pequeno Príncipe");
        livro.setAutor("Antoine de Saint-Exupéry");

        livro.exibirDetalhes();
    }
}
