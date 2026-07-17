package Base;

public class Libro {
    private final String autor, num_serie, titulo;
    private int cantidad_disponible;

    public Libro (String autor, String num_serie, String titulo, int cantidad_disponible){
        this.autor = autor;
        this.num_serie = num_serie;
        this.titulo = titulo; 
        this.cantidad_disponible = cantidad_disponible;

    }

     public void setcantidad( int cantidad_disponible){
        if (cantidad_disponible < 0 ) {
            throw new IllegalArgumentException("no puede ser un numero menor a 0");
        }
        this.cantidad_disponible = cantidad_disponible;
    }
     public String getautor (){
        return autor;
     }
     public String gettitulo (){
        return titulo;
     }

     public String getNum_serie() {
         return num_serie;
     }

     public int getCantidad_disponible() {
         return cantidad_disponible;
     }
     
     
}
