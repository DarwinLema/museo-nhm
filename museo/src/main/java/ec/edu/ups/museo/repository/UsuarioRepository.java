package ec.edu.ups.museo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ec.edu.ups.museo.entity.Usuario;

@Repository
// trae los metodos para guardar, buscar, listar y eliminar
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Busca un usuario por su correo
    // Si no existe ninguno, devuelve null
    Usuario findByCorreo(String correo);
}