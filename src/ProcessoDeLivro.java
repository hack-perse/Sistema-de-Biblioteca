public class ProcessoDeLivro {

    Livro livro = new Livro();

    //pegando o livro 1
    public void alugarLivro1() {
        if (livro.Livro1Disp) {
            livro.Livro1Disp = false;
            System.out.println("O livro " + livro.Livros[0] + " está em uso.");
        } else {
            System.out.println("Sinto muito, o livro não está disponível.");
        }
    }

        //pegando o livro2
       public void alugarLivro2() {
            if (livro.Livro2Disp) {
                livro.Livro2Disp = false;
                System.out.println("O livro " + livro.Livros[1] + " está em uso.");
            } else {
                System.out.println("Sinto muito, o livro não está disponível.");
            }
        }

    //pegando o livro3
    public void alugarLivro3() {
        if (livro.Livro3Disp) {
            livro.Livro3Disp = false;
            System.out.println("O livro " + livro.Livros[2] + " está em uso.");
        } else {
            System.out.println("Sinto muito, o livro não está disponível.");
        }
    }


    //FUNÇÕES DE DEVOLVER LIVROS

    public void devolverLivro1(){
        livro.Livro1Disp = true;
        System.out.println("Estou devolvendo o livro o livro." + livro.Livros[0]);
    }

    public void devolverLivro2(){
        livro.Livro1Disp = true;
        System.out.println("Estou devolvendo o livro o livro." + livro.Livros[1]);
    }

    public void devolverLivro3(){
        livro.Livro1Disp = true;
        System.out.println("Estou devolvendo o livro o livro." + livro.Livros[2]);
    }
}
