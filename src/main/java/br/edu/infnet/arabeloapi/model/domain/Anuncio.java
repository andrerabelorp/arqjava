package br.edu.infnet.arabeloapi.model.domain;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class Anuncio {
    private int id;
    private String titulo;
    private String descricao;
    private List<Integer> caracteristicasPresentes;
    private Conta anunciante;

    @Override
    public String toString() {
        return String.format("Anúncio ID %d, título %s", id, titulo);
    }
}
