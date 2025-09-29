package modelo;

public abstract class Enemigo extends Combatiente {
    
    public Enemigo(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
    }
    
    @Override
    public String atacar(Combatiente objetivo) {
        int golpe = getAtaque();
        objetivo.recibirGolpe(golpe);
        return getNombre() + " ataca a " + objetivo.getNombre() + " causando " + golpe + " de daño.";
    }
}