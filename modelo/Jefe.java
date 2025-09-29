package modelo;

public class Jefe extends Enemigo {
    public Jefe(String nombre) {
        super(nombre, 80, 15);
    }

    @Override
    public String usarHabilidadEspecial(Combatiente objetivo) {
        int golpeDoble = getAtaque() * 2;
        objetivo.recibirGolpe(golpeDoble);
        return getNombre() + " usa un golpe crítico sobre " + objetivo.getNombre() + " causando " + golpeDoble + " de daño.";
    }
}