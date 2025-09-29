package modelo;

public class Jugador extends Combatiente {

    private String mensajeInicioBatalla;
    public Jugador(String nombre) {
        super(nombre, 200, 30);
        this.mensajeInicioBatalla = "Volveré a convertir este reino en un lugar pacífico!";
    }
     public void setMensajeInicioBatalla(String mensaje) {
        if (mensaje != null && !mensaje.trim().isEmpty()) {
            this.mensajeInicioBatalla = mensaje;
        }
    }

    @Override
    public String getMensajeInicioBatalla() {
        return this.getNombre() + " dice: \"" + this.mensajeInicioBatalla + "\"";
    }

    @Override
    public String atacar(Combatiente objetivo) {
        int golpe = getAtaque();
        objetivo.recibirGolpe(golpe);
        return getNombre() + " ataca a " + objetivo.getNombre() + " causando " + golpe + " de daño.";
    }

    @Override
    public String usarHabilidadEspecial(Combatiente objetivo) {
        int curacion = 30;
        this.recibirGolpe(-curacion);
        
        return getNombre() + " usa su habilidad y obtiene " + curacion + " de vida!";
    }
}