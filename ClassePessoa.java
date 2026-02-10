public class ClassePessoa {
    private String nome;
    private int idade;

    public void setIdade(int idade) {

        this.idade = idade;

    }
    public int  getIdade() {

      return idade;

    }



    public void setNome(String nome) {
        this.nome = nome;
    }
    public String  getNome() {
        return nome;

    }


    public void Vetifica_Idade(){
        if (idade >= 18){
            System.out.println("você é maior de idade: ");
        }
        else {
            System.out.println("você têm menos de 18 anos de idade ");
        }

    }

}
