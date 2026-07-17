package Base;

public class Main {
    public static void main(String[] args) {
        Libro l1 = new Libro("G marquez", "123", "mil años de soledad", 5);
              l1.setcantidad(-1);
        System.out.println("titulo del libro: " + l1.gettitulo());
        System.out.println("autor: " + l1.getautor());
        System.out.println("numero de serie: "+ l1.getNum_serie());
        System.out.println("cantidad disponible: "+ l1.getCantidad_disponible());


        
    }
   
    
}
