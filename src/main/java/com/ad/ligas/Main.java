package com.ad.ligas;

import com.ad.ligas.db.HibernateUtil;
import com.ad.ligas.model.Entrenador;
import com.ad.ligas.model.Equipo;
import com.ad.ligas.model.Jugador;
import org.hibernate.Session;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {


            System.out.println("\n--- 1) TODOS LOS EQUIPOS ---");
            List<Equipo> equipos = session.createQuery("from Equipo", Equipo.class).list();
            for (Equipo e : equipos) {
                System.out.println(e.getId() + " - " + e.getNombreEquipo() + " (" + e.getCiudad() + ")");
            }


            System.out.println("\n--- 2) JUGADORES DEL EQUIPO id=2 ---");
            List<Jugador> jugadoresEquipo2 = session.createQuery(
                    "select j from Jugador j where j.equipo.id = :idEquipo", Jugador.class
            ).setParameter("idEquipo", 2).list();

            for (Jugador j : jugadoresEquipo2) {
                System.out.println(j.getId() + " - " + j.getNombre() + " | " + j.getPosicion() +
                        " | " + j.getValorMercado() + " | goles=" + j.getGoles());
            }


            System.out.println("\n--- 3) EQUIPOS DE LA LIGA id=1 ---");
            List<Equipo> equiposLiga1 = session.createQuery(
                    "select e from Equipo e where e.liga.id = :idLiga", Equipo.class
            ).setParameter("idLiga", 1).list();

            for (Equipo e : equiposLiga1) {
                System.out.println(e.getId() + " - " + e.getNombreEquipo());
            }


            System.out.println("\n--- 4) ENTRENADORES DE LA LIGA id=1 ---");
            List<Entrenador> entrenadoresLiga1 = session.createQuery(
                    """
                    select distinct e.entrenador
                    from Equipo e
                    where e.liga.id = :idLiga and e.entrenador is not null
                    """,
                    Entrenador.class
            ).setParameter("idLiga", 1).list();

            for (Entrenador t : entrenadoresLiga1) {
                System.out.println(t.getId() + " - " + t.getNombre() +
                        " | calificacion=" + t.getCalificacion() +
                        " | titulos=" + t.getTitulos());
            }

            System.out.println("\n Consultas realizadas correctamente.");

        } catch (Exception e) {
            System.out.println(" Error en consultas");
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}