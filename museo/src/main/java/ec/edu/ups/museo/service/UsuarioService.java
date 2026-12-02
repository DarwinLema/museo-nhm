package ec.edu.ups.museo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ec.edu.ups.museo.entity.Usuario;
import ec.edu.ups.museo.repository.UsuarioRepository;

@Service
public class UsuarioService {

    // Repositorio para consultar y guardar usuarios en la base
    @Autowired
    private UsuarioRepository usuarioRepository;

    // Registra un usuario nuevo con rol CLIENTE
    // Devuelve "OK" si se guardo, o un mensaje de error si algo fallo
    public String registrar(String nombre, String correo, String clave) {

        // Validar que el nombre no este vacio
        if (nombre.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }

        // Validar que el correo tenga arroba y punto
        if (!correo.contains("@") || !correo.contains(".")) {
            return "El correo no tiene un formato valido";
        }

        // Validar con una expresion regular que la clave tenga minimo 8 caracteres
        if (!clave.matches(".{8,}")) {
            return "La clave debe tener minimo 8 caracteres";
        }

        // Validar que el correo no este registrado todavia
        Usuario existente = usuarioRepository.findByCorreo(correo);
        if (existente != null) {
            return "Ese correo ya esta registrado";
        }

        // Crear el usuario y llenar sus datos
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        usuario.setClave(clave);
        usuario.setRol("CLIENTE");

        // Guardar el usuario en la base de datos
        usuarioRepository.save(usuario);

        // Si llego hasta aqui, todo salio bien
        return "OK";
    }

    // Revisa que el correo y la clave sean correctos
    // Devuelve el usuario si coinciden, o null
    public Usuario iniciarSesion(String correo, String clave) {

        // Buscar el usuario por correo
        Usuario usuario = usuarioRepository.findByCorreo(correo);

        // Si no existe el correo, no se puede entrar
        if (usuario == null) {
            return null;
        }

        // Si la clave guardada es igual a la escrita, se devuelve el usuario
        if (usuario.getClave().equals(clave)) {
            return usuario;
        }

        // Si la clave no es igual, no se puede entrar
        return null;
    }
}