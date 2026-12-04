package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;

public final class ServicioRegistro implements Registro {
    private final Registro registros;
    private final List<OyenteRegistro> llamados = new ArrayList<>();

    public ServicioRegistro(Registro registro) {
        this.registros = registro;
    }

    public void suscribir(OyenteRegistro oyente) {
        if (!llamados.contains(oyente)) {
            llamados.add(oyente);
        }
    }

    public void desuscribir(OyenteRegistro oyente) {
        llamados.remove(oyente);
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        boolean resultado = registros.registrar(solicitud);
        if (resultado) {
            for (OyenteRegistro oyente : List.copyOf(llamados)) {
                oyente.alAceptar(solicitud);
            }
        }
        return resultado;
    }
}