package testesAULA;

public class ObjetoAnimal {
	    
	    public static void main(String[] args) {
	        
	        Animal animal1 = new Animal();
	        Animal animal2 = new Animal();
	        Animal animal3 = new Animal();
	        Animal animal4 = new Animal();
	        
	
	        animal1.setNome("Rex");
	        animal1.setEspecie("Cachorro");
	        animal1.setIdade(5);
	        animal1.setCor("Marrom");
	        
	    
	        animal2.setNome("Mimi");
	        animal2.setEspecie("Gato");
	        animal2.setIdade(3);
	        animal2.setCor("Branco");
	        
	       
	        animal3.setNome("Pingo");
	        animal3.setEspecie("Cavalo");
	        animal3.setIdade(8);
	        animal3.setCor("Preto");
	        
	     
	        animal4.setNome("Zeca");
	        animal4.setEspecie("Papagaio");
	        animal4.setIdade(12);
	        animal4.setCor("Verde");
	        
	        System.out.println("DADOS COLETADOS");
	        System.out.println("Animal 1:");
	        System.out.println("Nome: " + animal1.getNome());
	        System.out.println("Espécie: " + animal1.getEspecie());
	        System.out.println("Idade: " + animal1.getIdade() + " anos");
	        System.out.println("Cor: " + animal1.getCor());
	        
	        System.out.println("Animal 2:");
	        System.out.println("Nome: " + animal2.getNome());
	        System.out.println("Espécie: " + animal2.getEspecie());
	        System.out.println("Idade: " + animal2.getIdade() + " anos");
	        System.out.println("Cor: " + animal2.getCor());
	        
	        System.out.println("Animal 3:");
	        System.out.println("Nome: " + animal3.getNome());
	        System.out.println("Espécie: " + animal3.getEspecie());
	        System.out.println("Idade: " + animal3.getIdade() + " anos");
	        System.out.println("Cor: " + animal3.getCor());
	        
	        System.out.println("Animal 4:");
	        System.out.println("Nome: " + animal4.getNome());
	        System.out.println("Espécie: " + animal4.getEspecie());
	        System.out.println("Idade: " + animal4.getIdade() + " anos");
	        System.out.println("Cor: " + animal4.getCor());
	    }
	}

