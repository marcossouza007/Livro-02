//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Autor autor1 = new Autor();
        autor1.nome = "J.R.R. Tolkien";
        autor1.email = "jrrtolkien@gmail.com";
        autor1.cpf = "123456785";

        Livro livro1 = new Livro();
        livro1.nome = "O Senhor dos Anéis";
        livro1.descricao = "Livro de fantasia";
        livro1.valor = 100;
        livro1.isbn = "123456789";

        livro1.autor = autor1;

        System.out.println("Valor original do livro: " + livro1.valor);

        livro1.aplicarDescontoDe(15);

        System.out.println("Valor do livro com desconto: " + livro1.valor);

    }
}