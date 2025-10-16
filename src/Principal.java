public class Principal {

    public static void main(String[] args) {
        Cliente cliente1 = new Cliente();
        Cliente cliente2 = new Cliente();
        Cliente cliente3 = new Cliente();

        //cada cliente escolhe seu livro que pode ou não estar disponível na biblioteca
        cliente1.escolhendondoLivro();
        cliente2.escolhendondoLivro();
        cliente3.escolhendondoLivro();

        //devolução de cada livro para liberar o uso dos outros clientes
        cliente1.devoler();
        cliente2.devoler();
        cliente3.devoler();

        //simulando um teste para ver se os livros estão livres
        cliente1.escolhendondoLivro();
        //nesse passo vou escolher um livro que eu sei que FOI usado para ver se a função devoler foi executa com exíto.
    }
}