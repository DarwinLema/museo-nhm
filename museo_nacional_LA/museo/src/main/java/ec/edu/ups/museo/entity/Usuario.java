package ec.edu.ups.museo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity

@Table(name = "usuario")
public class Usuario {

    // Llave primaria de la tabla
    @Id
    
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    // Nombre del usuario
    @Column(name = "nombre")
    private String nombre;

    // Correo del usuario 
    @Column(name = "correo")
    private String correo;

    // Clave encriptada del usuario
    @Column(name = "clave")
    private String clave;

    // Rol del usuario: ADMINISTRADOR, EMPLEADO o CLIENTE
    @Column(name = "rol")
    private String rol;

    // Getters y setters: permiten leer y cambiar cada atributo

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}