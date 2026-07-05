package com.example.ObligatorioHipodromo.presentador;

import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import com.example.ObligatorioHipodromo.modelo.Administrador;
import com.example.ObligatorioHipodromo.modelo.Fachada;
import com.example.ObligatorioHipodromo.modelo.IngresoInvalidoException;

@RestController
@RequestMapping("/admin")
public class PresentadorLoginAdmin {

    private final Fachada fachada;

    public PresentadorLoginAdmin(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/login")
    public Commands login(@RequestParam String nombreUsuario,@RequestParam String password,HttpSession session) throws IngresoInvalidoException {
        Administrador admin = fachada.loginAdministrador(nombreUsuario, password);
        fachada.registrarSesion(admin);
        session.setAttribute("admin", admin);
        return Commands.create(accesoPermitido());
    }

    @PostMapping("/logout")
    public Commands logout(HttpSession session) {
        Administrador adm = (Administrador) session.getAttribute("admin");
        if (adm != null) fachada.liberarSesion(adm);
        session.invalidate();
        return Commands.create(new Command("sesionFinalizada", ""));
    }

    private Command accesoPermitido() { 
        return new Command("accesoPermitido", ""); 
    }

}
