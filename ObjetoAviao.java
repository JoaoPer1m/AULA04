package testesAULA;

public class ObjetoAviao {

	  public static void main(String[] args) {
	        
	        Aviao aviao1 = new Aviao();
	        Aviao aviao2 = new Aviao();
	        Aviao aviao3 = new Aviao();
	        Aviao aviao4 = new Aviao();
	        
	        
	        aviao1.setModelo("Boeing 737");
	        aviao1.setCompanhia("GOL");
	        aviao1.setCapacidade("189 passageiros");
	        aviao1.setVelocidade(850);
	        
	
	        aviao2.setModelo("Airbus A320");
	        aviao2.setCompanhia("TAM");
	        aviao2.setCapacidade("180 passageiros");
	        aviao2.setVelocidade(840);
	        
	      
	        aviao3.setModelo("Boeing 777");
	        aviao3.setCompanhia("Emirates");
	        aviao3.setCapacidade("396 passageiros");
	        aviao3.setVelocidade(905);
	        
	        
	        aviao4.setModelo("Airbus A380");
	        aviao4.setCompanhia("Singapore Airlines");
	        aviao4.setCapacidade("853 passageiros");
	        aviao4.setVelocidade(900);
	        
	        System.out.println("DADOS COLETADOS");
	        System.out.println("Avião 1:");
	        System.out.println("Modelo: " + aviao1.getModelo());
	        System.out.println("Companhia: " + aviao1.getCompanhia());
	        System.out.println("Capacidade: " + aviao1.getCapacidade());
	        System.out.println("Velocidade: " + aviao1.getVelocidade() + " km/h");
	        
	        System.out.println("Avião 2:");
	        System.out.println("Modelo: " + aviao2.getModelo());
	        System.out.println("Companhia: " + aviao2.getCompanhia());
	        System.out.println("Capacidade: " + aviao2.getCapacidade());
	        System.out.println("Velocidade: " + aviao2.getVelocidade() + " km/h");
	        
	        System.out.println("Avião 3:");
	        System.out.println("Modelo: " + aviao3.getModelo());
	        System.out.println("Companhia: " + aviao3.getCompanhia());
	        System.out.println("Capacidade: " + aviao3.getCapacidade());
	        System.out.println("Velocidade: " + aviao3.getVelocidade() + " km/h");
	        
	        System.out.println("Avião 4:");
	        System.out.println("Modelo: " + aviao4.getModelo());
	        System.out.println("Companhia: " + aviao4.getCompanhia());
	        System.out.println("Capacidade: " + aviao4.getCapacidade());
	        System.out.println("Velocidade: " + aviao4.getVelocidade() + " km/h");
	    }
	}

