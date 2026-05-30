package Main;

import Pessoa.Funcionario;

public class Funcionarioteste01 {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario();

        funcionario.setNome("Matheus");
        funcionario.setIdade(24);
        funcionario.setSalarios(new double[]{1200, 987.32, 2000});

        funcionario.imprimir();
        funcionario.imprimeMediaSalarial();
//        System.out.println(" \nMedia Salarial " + funcionario.getMedia());

    }
}
