package testesAULA;

import java.util.Scanner;

public class ObjetoCliente {
    
      public static void main(String[] args) {
    	        Scanner scanner = new Scanner(System.in);
    	        
    	        Cliente cliente1 = new Cliente();
    	        Cliente cliente2 = new Cliente();
    	        
    	        System.out.println("DADOS DO PRIMEIRO CLIENTE");
    	        System.out.print("ID 1: ");
    	        cliente1.setId(scanner.nextInt());
    	        scanner.nextLine();
    	        
    	        System.out.print("Nome 1: ");
    	        cliente1.setNome(scanner.nextLine());
    	        
    	        System.out.print("Telefone 1: ");
    	        cliente1.setTelefone(scanner.nextLine());
    	        
    	        System.out.print("CPF 1: ");
    	        cliente1.setCpf(scanner.nextLine());
    	        
    	        System.out.print("RG 1: ");
    	        cliente1.setRg(scanner.nextLine());
    	        
    	        System.out.println("DADOS DO SEGUNDO CLIENTE");
    	        System.out.print("ID 2: ");
    	        cliente2.setId(scanner.nextInt());
    	        scanner.nextLine();
    	        
    	        System.out.print("Nome 2: ");
    	        cliente2.setNome(scanner.nextLine());
    	        
    	        System.out.print("Telefone 2: ");
    	        cliente2.setTelefone(scanner.nextLine());
    	        
    	        System.out.print("CPF 2: ");
    	        cliente2.setCpf(scanner.nextLine());
    	        
    	        System.out.print("RG 2: ");
    	        cliente2.setRg(scanner.nextLine());
    	        
    	        System.out.println("TESTANDO MÉTODOS");
    	        System.out.println("Cliente 1:");
    	        System.out.println("Id: " + cliente1.getId());
    	        System.out.println("Nome: " + cliente1.getNome());
    	        System.out.println("Telefone: " + cliente1.getTelefone());
    	        System.out.println("Cpf: " + cliente1.getCpf());
    	        System.out.println("Rg: " + cliente1.getRg());
    	        
    	        System.out.println("Cliente 2:");
    	        System.out.println("Id: " + cliente2.getId());
    	        System.out.println("Nome: " + cliente2.getNome());
    	        System.out.println("Telefone: " + cliente2.getTelefone());
    	        System.out.println("Cpf: " + cliente2.getCpf());
    	        System.out.println("Rg: " + cliente2.getRg());
    	   
    	        scanner.close();
    	    }
    	}