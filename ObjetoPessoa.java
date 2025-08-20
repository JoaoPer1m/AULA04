package testesAULA;

import java.util.Scanner;

public class ObjetoPessoa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();

     
        System.out.println("DADOS DA PRIMEIRA PESSOA");
        System.out.print("Nome 1: ");
        pessoa1.setNome(scanner.nextLine());

        System.out.print("Idade 1: ");
        pessoa1.setIdade(scanner.nextInt());
        scanner.nextLine(); 

        System.out.print("Endereço 1: ");
        pessoa1.setEndereco(scanner.nextLine());

        System.out.print("Profissão 1: ");
        pessoa1.setProfissao(scanner.nextLine());

        
        System.out.println("DADOS DA SEGUNDA PESSOA");
        System.out.print("Nome 2: ");
        pessoa2.setNome(scanner.nextLine());

        System.out.print("Idade 2: ");
        pessoa2.setIdade(scanner.nextInt());
        scanner.nextLine(); 

        System.out.print("Endereço 2: ");
        pessoa2.setEndereco(scanner.nextLine());

        System.out.print("Profissão 2: ");
        pessoa2.setProfissao(scanner.nextLine());

       
        System.out.println("DADOS COLETADOS");
        System.out.println("-----Pessoa 1:-----");
        System.out.println("Nome: " + pessoa1.getNome());
        System.out.println("Idade: " + pessoa1.getIdade());
        System.out.println("Endereço: " + pessoa1.getEndereco());
        System.out.println("Profissão: " + pessoa1.getProfissao());

        System.out.println("-----Pessoa 2:-----");
        System.out.println("Nome: " + pessoa2.getNome());
        System.out.println("Idade: " + pessoa2.getIdade());
        System.out.println("Endereço: " + pessoa2.getEndereco());
        System.out.println("Profissão: " + pessoa2.getProfissao());

  

        scanner.close();
    }
}