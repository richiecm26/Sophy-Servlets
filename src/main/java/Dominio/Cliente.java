package Dominio;

public class Cliente {
    private int Cod_cliente;
    private String nombre_razon_social;
    private long Identificacion_NIT;
    private String correo;
    private long Telefono;
    private String contacto;
    private String direccion;

    public Cliente( int cod_cliente,String nombre_razon_social, long identificacion_NIT, String correo, long telefono, String contacto, String direccion) {
        this.Cod_cliente = cod_cliente;
        this.nombre_razon_social = nombre_razon_social;
        Identificacion_NIT = identificacion_NIT;
        this.correo = correo;
        Telefono = telefono;
        this.contacto = contacto;
        this.direccion = direccion;
    }

    public Cliente(String nombre_razon_social, long identificacion_NIT,
                   String correo, long telefono, String contacto, String direccion) {
        this.nombre_razon_social = nombre_razon_social;
        this.Identificacion_NIT = identificacion_NIT;
        this.correo = correo;
        this.Telefono = telefono;
        this.contacto = contacto;
        this.direccion = direccion;
    }

    public Cliente(int cod_cliente) {
        Cod_cliente = cod_cliente;
    }

    public Cliente() {
    }

    public int getCod_cliente() {
        return Cod_cliente;
    }

    public void setCod_cliente(int cod_cliente) {
        Cod_cliente = cod_cliente;
    }

    public String getNombre_razon_social() {
        return nombre_razon_social;
    }

    public void setNombre_razon_social(String nombre_razon_social) {
        this.nombre_razon_social = nombre_razon_social;
    }

    public long getIdentificacion_NIT() {
        return Identificacion_NIT;
    }

    public void setIdentificacion_NIT(long identificacion_NIT) {
        Identificacion_NIT = identificacion_NIT;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public long getTelefono() {
        return Telefono;
    }

    public void setTelefono(long telefono) {
        Telefono = telefono;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
