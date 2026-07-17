public class Usuario {
    private final String id, nombre, email;

    public Usuario ( String id, String nombre, String email){
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("invalido, no puede estar vacio");
        }
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("invalido, no puede estar vacio ID");

        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("invalido, debe ingresar un correo correcto");
        }
        this.id= id;
        this.email = email; 
        this.nombre = nombre; 
    }

    public String getid (){
        return id;
    }

    public String getnombre (){
        return nombre;
    }

    public String getEmail() {
        return email;
    }
    
}
