package com.example.ObligatorioHipodromo.dtos;
import java.util.ArrayList;
import java.util.List;
import com.example.ObligatorioHipodromo.modelo.Modalidad;
public class ModalidadDto {
    private String nombre;

    public ModalidadDto(Modalidad m) { 
        this.nombre = m.getNombre(); 
    }

    public static List<ModalidadDto> fromList(List<Modalidad> list) {
        List<ModalidadDto> res = new ArrayList<>();
        for (Modalidad m : list) res.add(new ModalidadDto(m));
        return res;
    }

    public String getNombre() { 
        return nombre; 
    }
}
