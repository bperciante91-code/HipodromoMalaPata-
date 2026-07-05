package com.example.ObligatorioHipodromo.presentador;

import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import com.example.ObligatorioHipodromo.modelo.Fachada;
import com.example.ObligatorioHipodromo.modelo.IngresoInvalidoException;
import com.example.ObligatorioHipodromo.modelo.Jugador;

@RestController
@RequestMapping("/jugador")
public class PresentadorLoginJugador {

    private final Fachada fachada;

    public PresentadorLoginJugador(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/login")
    public Commands login(@RequestParam String nombreUsuario,@RequestParam String password,HttpSession session) throws IngresoInvalidoException {
        Jugador jugador = fachada.loginJugador(nombreUsuario, password);
        session.setAttribute("jugador", jugador);
        return Commands.create(accesoPermitido());
    }

    @PostMapping("/logout")
    public Commands logout(HttpSession session) {
        session.invalidate();
        return Commands.create(new Command("sesionFinalizada", ""));
    }

    private Command accesoPermitido() { 
        return new Command("accesoPermitido", ""); 
    }

}
