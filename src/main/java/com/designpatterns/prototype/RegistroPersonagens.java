package com.designpatterns.prototype;

import java.util.HashMap;
import java.util.Map;

public class RegistroPersonagens {
    Map<String, Personagem> prototipos;

    public RegistroPersonagens() {
        this.prototipos = new HashMap<>();
    }

    public void registrar(String chave, Personagem prototipo) {
        prototipos.put(chave, prototipo);
    }

    public Personagem criar(String chave) {
        Personagem prototipo = prototipos.get(chave);
        if (prototipo == null) {
            return null;
        }
        return prototipo.clonar();
    }

    public int getQuantidadeRegistrada() {
        return prototipos.size();
    }
}
