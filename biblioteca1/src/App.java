public class App {
    public static void main(String[] args) throws Exception {
    // Criação do objeto Aluno
    Aluno maria = new Aluno("Maria", 17, "A123");
    // Criação do objeto Livro
    Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899);

    // Exibe informações iniciais
    System.out.println(maria);
    System.out.println(livro);

    // Altera idade da aluna e título do livro
    maria.setIdade(18);
    livro.setTitulo("Memórias Póstumas de Brás Cubas");

    // Exibe informações após alterações
    System.out.println(maria);
    System.out.println(livro);
    }
}
