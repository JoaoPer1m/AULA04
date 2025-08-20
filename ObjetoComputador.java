package testesAULA;

import java.util.Scanner;

public class ObjetoComputador {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Computador computador1 = new Computador();
        Computador computador2 = new Computador();
        
        System.out.println("DADOS DO PRIMEIRO COMPUTADOR");
        System.out.print("Marca 1: ");
        computador1.setMarca(scanner.nextLine());
        
        System.out.print("Processador 1: ");
        computador1.setProcessador(scanner.nextLine());
        
        System.out.print("Memória RAM 1 (GB): ");
        computador1.setMemoriaRAM(scanner.nextInt());
        scanner.nextLine();
        
        System.out.print("Sistema Operacional 1: ");
        computador1.setSistemaOperacional(scanner.nextLine());
        
        System.out.println("DADOS DO SEGUNDO COMPUTADOR");
        System.out.print("Marca 2: ");
        computador2.setMarca(scanner.nextLine());
        
        System.out.print("Processador 2: ");
        computador2.setProcessador(scanner.nextLine());
        
        System.out.print("Memória RAM 2 (GB): ");
        computador2.setMemoriaRAM(scanner.nextInt());
        scanner.nextLine();
        
        System.out.print("Sistema Operacional 2: ");
        computador2.setSistemaOperacional(scanner.nextLine());
        
        System.out.println("DADOS COLETADOS");
        System.out.println("-----Computador 1:-----");
        System.out.println("Marca: " + computador1.getMarca());
        System.out.println("Processador: " + computador1.getProcessador());
        System.out.println("Memória RAM: " + computador1.getMemoriaRAM() + " GB");
        System.out.println("Sistema Operacional: " + computador1.getSistemaOperacional());
        
        System.out.println("-----Computador 2:-----");
        System.out.println("Marca: " + computador2.getMarca());
        System.out.println("Processador: " + computador2.getProcessador());
        System.out.println("Memória RAM: " + computador2.getMemoriaRAM() + " GB");
        System.out.println("Sistema Operacional: " + computador2.getSistemaOperacional());
        
        System.out.println("TESTANDO MÉTODOS");
        System.out.println("Computador 1:");
        System.out.println("marca: " + computador1.getMarca());
        System.out.println("Processador: " + computador1.getProcessador());
        System.out.println("Memoria RAM: " + computador1.getMemoriaRAM());
        System.out.println("Sistema Operacional: " + computador1.getSistemaOperacional());
        
        System.out.println("Computador 2:");
        System.out.println("marca: " + computador2.getMarca());
        System.out.println("Processador: " + computador2.getProcessador());
        System.out.println("Memoria RAM: " + computador2.getMemoriaRAM());
        System.out.println("Sistema Operacional: " + computador2.getSistemaOperacional());
   
        scanner.close();
    }
}