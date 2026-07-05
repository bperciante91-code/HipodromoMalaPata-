package com.example.ObligatorioHipodromo.dtos;
import java.util.ArrayList;
import java.util.List;
import com.example.ObligatorioHipodromo.modelo.Carrera;
import com.example.ObligatorioHipodromo.modelo.Estado;
import com.example.ObligatorioHipodromo.modelo.Jornada;
public class JornadaDto {
    private String fecha;
    private double totalApostado;
    private double totalPagado;
    private double comisiones;
    private double balance;
    private int totalCarreras;
    private int carrerasFinalizadas;
    private int carrerasPorCorrer;
    private List<CarreraFinalizadaDto> finalizadas;
    private List<CarreraDto> proximas;

    public JornadaDto(Jornada jornada, double comisionPct) {
        this.fecha = jornada.getFecha().toString();
        this.totalApostado = sumar(jornada, false);
        this.totalPagado = sumar(jornada, true);
        this.comisiones = totalApostado * comisionPct;
        this.balance = totalApostado - totalPagado;
        this.totalCarreras = jornada.getCarreras().size();
        List<Carrera> fin = filtrar(jornada, Estado.FINALIZADA, true);
        List<Carrera> prox = filtrar(jornada, Estado.FINALIZADA, false);
        fin.sort((a, b) -> b.getNumero() - a.getNumero());
        this.carrerasFinalizadas = fin.size();
        this.carrerasPorCorrer = prox.size();
        this.finalizadas = CarreraFinalizadaDto.fromList(fin);
        this.proximas = CarreraDto.fromList(prox);
    }

    private double sumar(Jornada j, boolean pagado) {
        double t = 0;
        for (Carrera c : j.getCarreras()) t += pagado ? c.getTotalPagado() : c.getTotalApostado();
        return t;
    }

    private List<Carrera> filtrar(Jornada j, Estado estado, boolean incluir) {
        List<Carrera> res = new ArrayList<>();
        for (Carrera c : j.getCarreras())
            if (incluir ? c.getEstado() == estado : c.getEstado() != estado) res.add(c);
        return res;
    }

    public String getFecha() { 
        return fecha; 
    }

    public double getTotalApostado() { 
        return totalApostado; 
    }

    public double getTotalPagado() { 
        return totalPagado; 
    }

    public double getComisiones() { 
        return comisiones; 
    }

    public double getBalance() { 
        return balance; 
    }

    public int getTotalCarreras() { 
        return totalCarreras; 
    }

    public int getCarrerasFinalizadas() { 
        return carrerasFinalizadas; 
    }

    public int getCarrerasPorCorrer() { 
        return carrerasPorCorrer; 
    }

    public List<CarreraFinalizadaDto> getFinalizadas() { 
        return finalizadas; 
    }

    public List<CarreraDto> getProximas() { 
        return proximas; 
    }
}
