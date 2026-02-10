public class MainAluno {
    public static void main(String[] args) {

        Aluno aluno = new Aluno();
        aluno.setNome("Ana");
        aluno.setNotas(new double[]{7.0, 8.5, 9.0});

        System.out.println("Nome do aluno: " + aluno.getNome());
        System.out.println("Média: " + aluno.calcularMedia());
    }
}
