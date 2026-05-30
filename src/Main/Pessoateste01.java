package Main;

import Pessoa.Pessoa;

public class Pessoateste01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
//        pessoa.nome = "Carlos";
//        pessoa.idade = 50;

        pessoa.setNome("Carlos");
        pessoa.setIdade(50);
//        pessoa.imprime();

        System.out.println(pessoa.getNome());
        System.out.println(pessoa.getIdade());
    }
}