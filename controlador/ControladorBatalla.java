package controlador;

import modelo.Combatiente;
import modelo.Jugador;
import modelo.Slime;
import modelo.Jefe;
import modelo.Enemigo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ControladorBatalla {
    private Jugador jugador;
    private List<Combatiente> enemigos;
    private Combatiente turnoActual;
    private int indiceTurno = 0;

    public ControladorBatalla() {
        this.jugador = new Jugador("Héroe de la profecía");
        this.enemigos = new ArrayList<>();
        this.enemigos.add(new Slime("Slime rojo"));
        this.enemigos.add(new Slime("Slime azul"));
        this.enemigos.add(new Jefe("Dragón de ojos azules"));

        this.turnoActual = this.jugador;
    }
    public Jugador getJugador() {
    return this.jugador;
    }
    
    public String getEstadoBatalla() {
        StringBuilder sb = new StringBuilder();
        sb.append("-Turno de: ").append(turnoActual.getNombre()).append(" -\n");
        sb.append(jugador.toString()).append("\n");
        
        for (int i = 0; i < enemigos.size(); i++) {
            Combatiente enemigo = enemigos.get(i);
            if (enemigo.estado()) {
                sb.append(" [").append(i + 1).append("] ").append(enemigo.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    public boolean batallaTerminada() {
        return !jugador.estado() || enemigosVivos().isEmpty();
    }

    public String getResultadoBatalla() {
        if (!jugador.estado()) {
            return "\nFin de la batalla" + jugador.getNombre() + " ha sido derrotado. El reino cayó en manos del enemigo...";
        } else if (enemigosVivos().isEmpty()) {
            return "\nFin de la batalla! Los enemigos han sido derrotados y el reino volvió a la paz.";
        }
        return "";
    }
    
    private List<Combatiente> enemigosVivos() {
        List<Combatiente> vivos = new ArrayList<>();
        for (Combatiente c : enemigos) {
            if (c.estado()) {
                vivos.add(c);
            }
        }
        return vivos;
    }

    public Combatiente proximoTurno() {
        enemigos.removeIf(c -> !c.estado());
        
        List<Combatiente> participantes = new ArrayList<>();
        if (jugador.estado()) {
            participantes.add(jugador);
        }
        participantes.addAll(enemigosVivos());

        if (participantes.isEmpty()) {
            turnoActual = null;
            return null;
        }

        if (indiceTurno >= participantes.size()) {
            indiceTurno = 0;
        }
        
        turnoActual = participantes.get(indiceTurno);
        indiceTurno++;
        
        return turnoActual;
    }

    public String ejecutarTurnoEnemigo() {
        if (turnoActual instanceof Enemigo) {
            Random rand = new Random();
            int accion = rand.nextInt(10);
            
            if (turnoActual instanceof Jefe && accion < 3) {
                return ((Jefe)turnoActual).usarHabilidadEspecial(jugador);
            } else {
                return turnoActual.atacar(jugador);
            }
        }
        return "";
    }
    
    public String ataqueJugador(int indiceEnemigo) {
        List<Combatiente> vivos = enemigosVivos();
        if (indiceEnemigo > 0 && indiceEnemigo <= vivos.size()) {
            Combatiente objetivo = vivos.get(indiceEnemigo - 1);
            return jugador.atacar(objetivo);
        }
        return "Objetivo inválido. Intenta con otro.";
    }
    
    public String habilidadEspecialJugador() {
        return jugador.usarHabilidadEspecial(jugador);
    }
}