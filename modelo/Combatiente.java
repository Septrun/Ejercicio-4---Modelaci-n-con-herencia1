package modelo;

public abstract class Combatiente {
    private String nombre;
    private int vida;
    private int ataque;
    private int vidaMaxima;

    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.vidaMaxima = vida;
    }

    public String getMensajeInicioBatalla() {
        return this.getNombre() + " se prepara para la batalla.";
    }
    
    public abstract String atacar(Combatiente objetivo);

    public String usarHabilidadEspecial(Combatiente objetivo) {
        return getNombre() + " pasa su turno.";
    }

    public void recibirGolpe(int golpe) {
        this.vida -= golpe;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public boolean estado() {
        return vida > 0;
    }
    
    public int getVidaMaxima() {
        return vidaMaxima;
    }

    @Override
    public String toString() {
        return nombre + " (Vida: " + vida + "/" + vidaMaxima + ", Ataque: " + ataque + ")";
    }
}