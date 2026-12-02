package ec.edu.ups.museo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ec.edu.ups.museo.entity.Usuario;
import ec.edu.ups.museo.service.UsuarioService;
import jakarta.servlet.http.HttpSession;

@Controller
public class UsuarioController {

    // Servicio con la logica de usuarios
    @Autowired
    private UsuarioService usuarioService;

    // Muestra la pagina registro.html
    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro";
    }

    // Recibe los datos del formulario de registro
    @PostMapping("/registro")
    public String registrar(@RequestParam String nombre,
                            @RequestParam String correo,
                            @RequestParam String clave,
                            Model model) {

        // El servicio devuelve "OK" o un mensaje de error
        String resultado = usuarioService.registrar(nombre, correo, clave);

        // Si es ok se muestra exito, si no se muestra el error
        if (resultado.equals("OK")) {
            model.addAttribute("exito", "Registro exitoso");
        } else {
            model.addAttribute("error", resultado);
        }

        // Se vuelve a mostrar la pagina de registro
        return "registro";
    }

    // login.html
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    // Recibe los datos del formulario de login
    @PostMapping("/login")
    public String iniciarSesion(@RequestParam String correo,
                                @RequestParam String clave,
                                HttpSession session,
                                Model model) {

        // El servicio devuelve el usuario, o null si los datos son incorrectos
        Usuario usuario = usuarioService.iniciarSesion(correo, clave);

        // Si es null, se vuelve al login con un mensaje de error
        if (usuario == null) {
            model.addAttribute("error", "Correo o clave incorrectos");
            return "login";
        }

        // Si es correcto, se guarda el usuario en la sesion
        session.setAttribute("usuarioLogueado", usuario);

        // Se manda al panel
        return "redirect:/panel";
    }

    // Pagina a la que se llega despues de iniciar sesion
    @GetMapping("/panel")
    public String mostrarPanel(HttpSession session, Model model) {

        // Se obtiene el usuario guardado en la sesion
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        // Si no hay nadie con sesion iniciada, se a al login
        if (usuario == null) {
            return "redirect:/login";
        }

        // Se envia el usuario a la pagina para mostrar sus datos
        model.addAttribute("usuario", usuario);
        return "panel";
    }

    // Cierra la sesion y regresa al login
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}