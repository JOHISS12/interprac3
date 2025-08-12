package informacion.DTO;

public class DatosDTO {
    String Nombre;
    String Edad;
    String Correo;
    String NumeroCelular;

    public DatosDTO() {
    }

    public DatosDTO(String Nombre, String Edad, String Correo, String NumeroCelular) {
        this.Nombre = Nombre;
        this.Edad = Edad;
        this.Correo = Correo;
        this.NumeroCelular = NumeroCelular;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }

    public String getEdad() {
        return Edad;
    }

    public void setEdad(String edad) {
        this.Edad = edad;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String correo) {
        this.Correo = correo;
    }

    public String getNumeroCel() {
        return NumeroCelular;
    }

    public void setNumerocel(String NumeroCelular) {
        this.NumeroCelular = NumeroCelular;
    }   
}