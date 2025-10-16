import javax.swing.*;
import java.util.Scanner;

public class Cliente {
    String livroEscolhido;

    Scanner teclado = new Scanner(System.in);                             //objeto scanner
    Livro classeLivro = new Livro();                                     //objeto livro
    ProcessoDeLivro pLivro = new ProcessoDeLivro();                     //objeto ProcessoDeLivro

    public void escolhendondoLivro(){
        classeLivro.mostrarLivros();
        livroEscolhido = teclado.nextLine();


        //POR ALGUM MOTIVO SÓ FUNCIONOU COM O EQUALS()
        if (livroEscolhido.equals(classeLivro.Livros[0])){ //se o livro digitado for o n0, vamos alugar esse livro
            //valida se o livro1 está livre
            if (classeLivro.Livro1Disp){
                pLivro.alugarLivro1();
                classeLivro.Livro1Disp = false; //deixa o livro1 em indisponível
            } else {
                JOptionPane.showMessageDialog(null, "Sinto muito o livro já está em uso...");
            }
        } else if (livroEscolhido.equals(classeLivro.Livros[1])){ //se o livro digitado for o n1, vamos alugar esse livro
            //valida se o livro2 está livre
            if (classeLivro.Livro2Disp){
                pLivro.alugarLivro2();
                classeLivro.Livro2Disp = false;  //deixa o livro2 em indisponível
            } else {
                JOptionPane.showMessageDialog(null, "Sinto muito o livro já está em uso...");
            }

        } else if (livroEscolhido.equals(classeLivro.Livros[2])){ //se o livro digitado for o n2, vamos alugar esse livro
            //valida se o livro3 está livre
            if (classeLivro.Livro3Disp) {
                pLivro.alugarLivro3();
                classeLivro.Livro3Disp = false;  //deixa o livro3 em indisponível
            } else {
                JOptionPane.showMessageDialog(null, "Sinto muito o livro já está em uso...");
            }

        } else{
            System.out.println("Tente um livro que está dentro da biblioteca..."); //caso livro digitado não esteja na estante
        }
    }

    public void devoler(){
        if (livroEscolhido.equals(classeLivro.Livros[0])){
            pLivro.devolverLivro1();                    //devolvendo o livro 1
            classeLivro.Livro1Disp = true;

        } else if (livroEscolhido.equals(classeLivro.Livros[1])){
            pLivro.devolverLivro2();                    //devolvendo o livro 2
            classeLivro.Livro2Disp = true;

        } else if (livroEscolhido.equals(classeLivro.Livros[2])){
            pLivro.devolverLivro2();                    //devolvendo o livro 3
            classeLivro.Livro3Disp = true;
        }
    }

}
