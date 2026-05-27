package com.designpatterns.prototype;

import java.util.ArrayList;
import java.util.List;

public class Personagem implements IPrototipo {
    String nome;
    String classe;
    int nivel;
    int vida;
    List<String> habilidades;

    public Personagem(String nome, String classe, int nivel, int vida) {
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.vida = vida;
        this.habilidades = new ArrayList<>();
    }

    public void adicionarHabilidade(String habilidade) {
        habilidades.add(habilidade);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getClasse() {
        return classe;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVida() {
        return vida;
    }

    public List<String> getHabilidades() {
        return habilidades;
    }

    @Override
    public Personagem clonar() {
        Personagem copia = new Personagem(this.nome, this.classe, this.nivel, this.vida);
        // deep copy: cria uma NOVA lista, em vez de compartilhar a referencia
        copia.habilidades = new ArrayList<>(this.habilidades);
        return copia;
    }
}
