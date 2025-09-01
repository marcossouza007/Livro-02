public class Livro {
    String nome;
    String descricao;
    double valor;
    String isbn;
    Autor autor;

    void mostrarDetalhes() {
        System.out.println("Detalhes do Livro");
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Valor: " + valor);
        System.out.println("ISBN: " + isbn);

        if (autor != null) {
            autor.mostrarDetalhes();
        } else {
            System.out.println("Autor não definido");
        }

        System.out.println("--");
    }

    void aplicarDescontoDe(double porcentagem) {
        if (porcentagem > 20) {
            System.out.println("Desconto não pode ser maior que 20%");
            return;
        }

        double desconto = valor * (porcentagem / 100);   // calcula o desconto
        double novoValor = valor - desconto;             // valor com desconto

        System.out.println("Aplicando desconto de " + porcentagem + "%");
        System.out.println("Valor do desconto: R$ " + desconto);
        System.out.println("Novo valor do livro: R$ " + novoValor);

        valor = novoValor; // atualiza o valor do livro
    }
}