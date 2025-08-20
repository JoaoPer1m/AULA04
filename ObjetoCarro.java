package testesAULA;

public class ObjetoCarro {
    
    public static void main(String[] args) {
        
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();
        Carro carro3 = new Carro();
        Carro carro4 = new Carro();
        
  
        carro1.setMarca("Toyota");
        carro1.setModelo("Corolla");
        carro1.setCor("Prata");
        carro1.setAno(2022);
        

        carro2.setMarca("Honda");
        carro2.setModelo("Civic");
        carro2.setCor("Azul");
        carro2.setAno(2023);
        
    
        carro3.setMarca("Volkswagen");
        carro3.setModelo("Golf");
        carro3.setCor("Branco");
        carro3.setAno(2021);
        
       
        carro4.setMarca("Ford");
        carro4.setModelo("Focus");
        carro4.setCor("Vermelho");
        carro4.setAno(2020);
        
        System.out.println("DADOS COLETADOS");
        System.out.println("Carro 1:");
        System.out.println("Marca: " + carro1.getMarca());
        System.out.println("Modelo: " + carro1.getModelo());
        System.out.println("Cor: " + carro1.getCor());
        System.out.println("Ano: " + carro1.getAno());
        
        System.out.println("Carro 2:");
        System.out.println("Marca: " + carro2.getMarca());
        System.out.println("Modelo: " + carro2.getModelo());
        System.out.println("Cor: " + carro2.getCor());
        System.out.println("Ano: " + carro2.getAno());
        
        System.out.println("Carro 3:");
        System.out.println("Marca: " + carro3.getMarca());
        System.out.println("Modelo: " + carro3.getModelo());
        System.out.println("Cor: " + carro3.getCor());
        System.out.println("Ano: " + carro3.getAno());
        
        System.out.println("Carro 4:");
        System.out.println("Marca: " + carro4.getMarca());
        System.out.println("Modelo: " + carro4.getModelo());
        System.out.println("Cor: " + carro4.getCor());
        System.out.println("Ano: " + carro4.getAno());
    }
}