import javax.swing.*;

public class Livro {
    int isbn, dataLancamento;
    String autor;
    String[] Livros = {"livro01","livro02","livro03"};

    public void mostrarLivros(){
        JOptionPane.showMessageDialog(null,"LIVROS DA LIVRARIA: \nESCOLHA UM DENTRE ESSES \n\nOpção01: " + Livros[0] + "\nOpção02: " + Livros[1] + "\nOpção03: " + Livros[2]);
    }

    boolean Livro1Disp = true;
    boolean Livro2Disp = true;
    boolean Livro3Disp = true;

}
