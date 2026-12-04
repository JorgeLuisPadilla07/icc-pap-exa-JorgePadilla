package edu.ups.pap.exa;

import java.util.Set;

public final class ConfiguracionRegistro {
    private static final ConfiguracionRegistro instancia = new ConfiguracionRegistro();
    private final Set<String> dominios = Set.of("ups.edu.ec", "est.ups.edu.ec");

    private ConfiguracionRegistro(){}

    public static ConfiguracionRegistro obtenerInstancia() {
        return instancia;
    }

    public Set<String> dominiosPermitidos() {     
        return dominios;
    }
}
