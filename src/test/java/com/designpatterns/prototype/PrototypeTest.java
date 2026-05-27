package com.designpatterns.prototype;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrototypeTest {
    private Personagem montarGuerreiro() {
        Personagem g = new Personagem("Guerreiro Base", "Guerreiro", 1, 100);
        g.adicionarHabilidade("Ataque com espada");
        g.adicionarHabilidade("Defesa com escudo");
        return g;
    }

    @Test
    void cloneDeveCopiarOsAtributosPrimitivos() {
        Personagem original = montarGuerreiro();
        Personagem clone = original.clonar();

        assertEquals("Guerreiro Base", clone.getNome());
        assertEquals("Guerreiro", clone.getClasse());
        assertEquals(1, clone.getNivel());
        assertEquals(100, clone.getVida());
    }

    @Test
    void cloneDeveSerUmaInstanciaDiferenteDoOriginal() {
        Personagem original = montarGuerreiro();
        Personagem clone = original.clonar();
        assertNotSame(original, clone);
    }

    @Test
    void cloneDeveCopiarAsHabilidades() {
        Personagem original = montarGuerreiro();
        Personagem clone = original.clonar();

        assertEquals(2, clone.getHabilidades().size());
        assertTrue(clone.getHabilidades().contains("Ataque com espada"));
        assertTrue(clone.getHabilidades().contains("Defesa com escudo"));
    }

    @Test
    void aListaDeHabilidadesDoCloneDeveSerInstanciaDiferente() {
        Personagem original = montarGuerreiro();
        Personagem clone = original.clonar();
        // prova de deep copy: as listas sao objetos distintos
        assertNotSame(original.getHabilidades(), clone.getHabilidades());
    }

    @Test
    void modificarHabilidadesDoCloneNaoDeveAfetarOOriginal() {
        Personagem original = montarGuerreiro();
        Personagem clone = original.clonar();

        clone.adicionarHabilidade("Grito de guerra");

        assertEquals(3, clone.getHabilidades().size());
        assertEquals(2, original.getHabilidades().size());
    }

    @Test
    void modificarNomeDoCloneNaoDeveAfetarOOriginal() {
        Personagem original = montarGuerreiro();
        Personagem clone = original.clonar();

        clone.setNome("Aragorn");

        assertEquals("Aragorn", clone.getNome());
        assertEquals("Guerreiro Base", original.getNome());
    }

    @Test
    void registroDeveClonarPrototipoRegistrado() {
        RegistroPersonagens registro = new RegistroPersonagens();
        registro.registrar("guerreiro", montarGuerreiro());

        Personagem novo = registro.criar("guerreiro");

        assertEquals("Guerreiro", novo.getClasse());
        assertEquals(2, novo.getHabilidades().size());
    }

    @Test
    void registroDeveCriarInstanciasIndependentes() {
        RegistroPersonagens registro = new RegistroPersonagens();
        registro.registrar("guerreiro", montarGuerreiro());

        Personagem p1 = registro.criar("guerreiro");
        Personagem p2 = registro.criar("guerreiro");

        p1.setNome("Conan");
        p2.setNome("Geralt");

        assertNotSame(p1, p2);
        assertEquals("Conan", p1.getNome());
        assertEquals("Geralt", p2.getNome());
    }

    @Test
    void registroDeveContarPrototiposRegistrados() {
        RegistroPersonagens registro = new RegistroPersonagens();
        registro.registrar("guerreiro", montarGuerreiro());
        registro.registrar("mago", new Personagem("Mago Base", "Mago", 1, 60));

        assertEquals(2, registro.getQuantidadeRegistrada());
    }
}
