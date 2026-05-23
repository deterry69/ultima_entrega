import dao.*;
import modelo.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("objectdb:gestion_global.odb");
        ProyectoDAO proyectoDAO = new ProyectoDAO(emf);
        DesarrolladorDAO desarrolladorDAO = new DesarrolladorDAO(emf);

        Connection connMySQL = null;
        try {
            connMySQL = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/tu_base_datos", "root", "");
        } catch (SQLException e) {
            System.err.println("Error conectando a MySQL: " + e.getMessage());
            return;
        }
        EventoDAO eventoDAO = new EventoDAO(connMySQL);
        AsistenteDAO asistenteDAO = new AsistenteDAO(connMySQL);

        EntityManager emClean = emf.createEntityManager();
        emClean.getTransaction().begin();
        emClean.createQuery("DELETE FROM Desarrollador d").executeUpdate();
        emClean.createQuery("DELETE FROM Proyecto p").executeUpdate();
        emClean.getTransaction().commit();
        emClean.close();

        try (Statement stmt = connMySQL.createStatement()) {
            stmt.executeUpdate("DELETE FROM inscripciones");
            stmt.executeUpdate("DELETE FROM asistentes");
            stmt.executeUpdate("DELETE FROM eventos");
        } catch (SQLException e) {
            System.err.println("Error vaciando MySQL: " + e.getMessage());
        }

        Evento e1 = new Evento(0, "Concierto Rock", "Madrid", "2026-05-10", 50.00);
        Evento e2 = new Evento(0, "Taller de Fotografia", "Barcelona", "2026-06-15", 30.00);
        Evento e3 = new Evento(0, "Charla IA", "Valencia", "2026-04-20", 0.00);
        Evento e4 = new Evento(0, "Festival Indie", "Bilbao", "2026-07-01", 70.00);
        Evento e5 = new Evento(0, "Curso Programacion", "Sevilla", "2026-05-25", 100.00);
        Evento e6 = new Evento(0, "Conferencia Marketing", "Madrid", "2026-06-05", 40.00);
        Evento e7 = new Evento(0, "Taller Cocina", "Valencia", "2026-04-18", 25.00);
        Evento e8 = new Evento(0, "Evento Gaming", "Barcelona", "2026-07-10", 60.00);
        Evento e9 = new Evento(0, "Seminario Finanzas", "Madrid", "2026-05-30", 80.00);
        Evento e10 = new Evento(0, "Exposicion Arte", "Bilbao", "2026-04-12", 15.00);

        eventoDAO.insertarEvento(e1); eventoDAO.insertarEvento(e2); eventoDAO.insertarEvento(e3);
        eventoDAO.insertarEvento(e4); eventoDAO.insertarEvento(e5); eventoDAO.insertarEvento(e6);
        eventoDAO.insertarEvento(e7); eventoDAO.insertarEvento(e8); eventoDAO.insertarEvento(e9);
        eventoDAO.insertarEvento(e10);

        Asistente a1  = new Asistente(0, "Ana Lopez",      "ana@example.com",    25);
        Asistente a2  = new Asistente(0, "Luis Garcia",    "luis@example.com",   30);
        Asistente a3  = new Asistente(0, "Marta Perez",    "marta@example.com",  22);
        Asistente a4  = new Asistente(0, "Carlos Ruiz",    "carlos@example.com", 40);
        Asistente a5  = new Asistente(0, "Lucia Torres",   "lucia@example.com",  28);
        Asistente a6  = new Asistente(0, "Juan Sanchez",   "juan@example.com",   35);
        Asistente a7  = new Asistente(0, "Elena Martin",   "elena@example.com",  27);
        Asistente a8  = new Asistente(0, "Jorge Diaz",     "jorge@example.com",  45);
        Asistente a9  = new Asistente(0, "Sara Romero",    "sara@example.com",   19);
        Asistente a10 = new Asistente(0, "David Navarro",  "david@example.com",  33);

        asistenteDAO.insertarAsistente(a1); asistenteDAO.insertarAsistente(a2);
        asistenteDAO.insertarAsistente(a3); asistenteDAO.insertarAsistente(a4);
        asistenteDAO.insertarAsistente(a5); asistenteDAO.insertarAsistente(a6);
        asistenteDAO.insertarAsistente(a7); asistenteDAO.insertarAsistente(a8);
        asistenteDAO.insertarAsistente(a9); asistenteDAO.insertarAsistente(a10);

        asistenteDAO.inscribirEnEvento(a1.getId(), e1.getId(), "2026-04-01");
        asistenteDAO.inscribirEnEvento(a1.getId(), e3.getId(), "2026-04-02");
        asistenteDAO.inscribirEnEvento(a1.getId(), e5.getId(), "2026-04-03");
        asistenteDAO.inscribirEnEvento(a2.getId(), e2.getId(), "2026-04-01");
        asistenteDAO.inscribirEnEvento(a2.getId(), e4.getId(), "2026-04-05");
        asistenteDAO.inscribirEnEvento(a2.getId(), e6.getId(), "2026-04-06");
        asistenteDAO.inscribirEnEvento(a3.getId(), e1.getId(), "2026-04-02");
        asistenteDAO.inscribirEnEvento(a3.getId(), e7.getId(), "2026-04-04");
        asistenteDAO.inscribirEnEvento(a3.getId(), e8.getId(), "2026-04-05");
        asistenteDAO.inscribirEnEvento(a4.getId(), e3.getId(), "2026-04-01");
        asistenteDAO.inscribirEnEvento(a4.getId(), e9.getId(), "2026-04-06");
        asistenteDAO.inscribirEnEvento(a4.getId(), e10.getId(), "2026-04-07");
        asistenteDAO.inscribirEnEvento(a5.getId(), e2.getId(), "2026-04-03");
        asistenteDAO.inscribirEnEvento(a5.getId(), e5.getId(), "2026-04-04");
        asistenteDAO.inscribirEnEvento(a5.getId(), e6.getId(), "2026-04-05");
        asistenteDAO.inscribirEnEvento(a6.getId(), e4.getId(), "2026-04-02");
        asistenteDAO.inscribirEnEvento(a6.getId(), e7.getId(), "2026-04-03");
        asistenteDAO.inscribirEnEvento(a6.getId(), e8.getId(), "2026-04-06");
        asistenteDAO.inscribirEnEvento(a7.getId(), e1.getId(), "2026-04-01");
        asistenteDAO.inscribirEnEvento(a7.getId(), e9.getId(), "2026-04-05");
        asistenteDAO.inscribirEnEvento(a7.getId(), e10.getId(), "2026-04-06");
        asistenteDAO.inscribirEnEvento(a8.getId(), e3.getId(), "2026-04-02");
        asistenteDAO.inscribirEnEvento(a8.getId(), e5.getId(), "2026-04-03");
        asistenteDAO.inscribirEnEvento(a8.getId(), e8.getId(), "2026-04-07");
        asistenteDAO.inscribirEnEvento(a9.getId(), e6.getId(), "2026-04-01");
        asistenteDAO.inscribirEnEvento(a9.getId(), e7.getId(), "2026-04-02");
        asistenteDAO.inscribirEnEvento(a9.getId(), e10.getId(), "2026-04-04");
        asistenteDAO.inscribirEnEvento(a10.getId(), e2.getId(), "2026-04-03");
        asistenteDAO.inscribirEnEvento(a10.getId(), e4.getId(), "2026-04-05");
        asistenteDAO.inscribirEnEvento(a10.getId(), e9.getId(), "2026-04-06");

        Proyecto p1 = new Proyecto("Sistema ERP", 50000.0, "Java");
        Proyecto p2 = new Proyecto("App Delivery", 12000.0, "Kotlin");
        Proyecto p3 = new Proyecto("Portal E-commerce", 25000.0, "JavaScript");
        Proyecto p4 = new Proyecto("Motor IA Clasificador", 80000.0, "Python");
        Proyecto p5 = new Proyecto("Dashboard Cripto", 15000.0, "TypeScript");
        Proyecto p6 = new Proyecto("Gestor Hospitalario", 45000.0, "Java");
        Proyecto p7 = new Proyecto("Red Social Gaming", 30000.0, "C#");
        Proyecto p8 = new Proyecto("App Finanzas Personales", 8000.0, "Swift");
        Proyecto p9 = new Proyecto("Sistema Logistica", 60000.0, "Go");
        Proyecto p10 = new Proyecto("Analitica Big Data", 95000.0, "Python");

        proyectoDAO.insertarProyecto(p1); proyectoDAO.insertarProyecto(p2);
        proyectoDAO.insertarProyecto(p3); proyectoDAO.insertarProyecto(p4);
        proyectoDAO.insertarProyecto(p5); proyectoDAO.insertarProyecto(p6);
        proyectoDAO.insertarProyecto(p7); proyectoDAO.insertarProyecto(p8);
        proyectoDAO.insertarProyecto(p9); proyectoDAO.insertarProyecto(p10);

        Desarrollador d1 = new Desarrollador("Ana Garcia", 5, 35000.0);
        Desarrollador d2 = new Desarrollador("Luis Perez", 2, 20000.0);
        Desarrollador d3 = new Desarrollador("Marta Ruiz", 8, 50000.0);
        Desarrollador d4 = new Desarrollador("Carlos Soler", 1, 15000.0);
        Desarrollador d5 = new Desarrollador("Elena Beltran", 12, 65000.0);
        Desarrollador d6 = new Desarrollador("Jorge Sanz", 4, 30000.0);
        Desarrollador d7 = new Desarrollador("Sofia Vega", 6, 40000.0);
        Desarrollador d8 = new Desarrollador("Pablo Lara", 3, 25000.0);
        Desarrollador d9 = new Desarrollador("Lucia Ortiz", 10, 55000.0);
        Desarrollador d10 = new Desarrollador("Ivan Cano", 7, 42000.0);

        desarrolladorDAO.insertarDesarrollador(d1); desarrolladorDAO.insertarDesarrollador(d2);
        desarrolladorDAO.insertarDesarrollador(d3); desarrolladorDAO.insertarDesarrollador(d4);
        desarrolladorDAO.insertarDesarrollador(d5); desarrolladorDAO.insertarDesarrollador(d6);
        desarrolladorDAO.insertarDesarrollador(d7); desarrolladorDAO.insertarDesarrollador(d8);
        desarrolladorDAO.insertarDesarrollador(d9); desarrolladorDAO.insertarDesarrollador(d10);

        desarrolladorDAO.asignarDesarrollador(d1.getId(), p1.getId());
        desarrolladorDAO.asignarDesarrollador(d1.getId(), p6.getId());
        desarrolladorDAO.asignarDesarrollador(d2.getId(), p2.getId());
        desarrolladorDAO.asignarDesarrollador(d2.getId(), p3.getId());
        desarrolladorDAO.asignarDesarrollador(d3.getId(), p1.getId());
        desarrolladorDAO.asignarDesarrollador(d3.getId(), p4.getId());
        desarrolladorDAO.asignarDesarrollador(d3.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d4.getId(), p2.getId());
        desarrolladorDAO.asignarDesarrollador(d5.getId(), p4.getId());
        desarrolladorDAO.asignarDesarrollador(d5.getId(), p9.getId());
        desarrolladorDAO.asignarDesarrollador(d5.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d6.getId(), p6.getId());
        desarrolladorDAO.asignarDesarrollador(d6.getId(), p7.getId());
        desarrolladorDAO.asignarDesarrollador(d7.getId(), p3.getId());
        desarrolladorDAO.asignarDesarrollador(d7.getId(), p5.getId());
        desarrolladorDAO.asignarDesarrollador(d7.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d8.getId(), p5.getId());
        desarrolladorDAO.asignarDesarrollador(d8.getId(), p8.getId());
        desarrolladorDAO.asignarDesarrollador(d9.getId(), p1.getId());
        desarrolladorDAO.asignarDesarrollador(d9.getId(), p9.getId());
        desarrolladorDAO.asignarDesarrollador(d9.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d10.getId(), p4.getId());
        desarrolladorDAO.asignarDesarrollador(d10.getId(), p7.getId());
        desarrolladorDAO.asignarDesarrollador(d10.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d2.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d4.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d6.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d8.getId(), p10.getId());
        desarrolladorDAO.asignarDesarrollador(d3.getId(), p9.getId());
        desarrolladorDAO.asignarDesarrollador(d10.getId(), p9.getId());

        System.out.println("\n=== UD6: EVENTOS Y ASISTENTES ===");

        System.out.println("\n1. Todos los eventos con nº de asistentes:");
        eventoDAO.obtenerTodosEventosConNumeroAsistentes()
                .forEach((nombre, total) -> System.out.println("   " + nombre + " → " + total));

        System.out.println("\n2. Asistentes del evento '" + e1.getNombre() + "':");
        eventoDAO.obtenerAsistentesPorEvento(e1.getId())
                .forEach(a -> System.out.println("   " + a));

        System.out.println("\n3. Eventos con más de 2 asistentes:");
        eventoDAO.obtenerEventosConMasDe2Asistentes()
                .forEach(e -> System.out.println("   " + e));

        System.out.println("\n4. Top 3 eventos con más ingresos:");
        eventoDAO.obtenerTop3EventosIngresos()
                .forEach(e -> System.out.println("   " + e));

        System.out.println("\n5. Evento más caro en Madrid:");
        System.out.println("   " + eventoDAO.obtenerEventoMasCaroPorUbicacion("Madrid"));

        System.out.println("\n6. Todos los asistentes con gasto total:");
        asistenteDAO.obtenerTodosAsistentesConGastoTotal()
                .forEach((nombre, gasto) -> System.out.println("   " + nombre + " → " + gasto + "€"));

        System.out.println("\n7. Edad media de asistentes: " + asistenteDAO.obtenerEdadMedia());

        System.out.println("\n8. Asistentes sin inscripción:");
        asistenteDAO.obtenerAsistentesSinInscripcion()
                .forEach(a -> System.out.println("   " + a));

        System.out.println("\n--- CRUD prueba Evento ---");
        Evento eventoTemp = new Evento(0, "Evento Test", "Sevilla", "2026-08-01", 20.00);
        eventoDAO.insertarEvento(eventoTemp);
        System.out.println("Insertado: " + eventoTemp);
        eventoDAO.actualizar(eventoTemp.getId(), "Evento Test Actualizado", "Sevilla", "2026-08-01", 25.00);
        System.out.println("Actualizado id=" + eventoTemp.getId());
        eventoDAO.eliminar(eventoTemp.getId());
        System.out.println("Eliminado id=" + eventoTemp.getId());

        System.out.println("\n--- CRUD prueba Asistente ---");
        Asistente asistenteTemp = new Asistente(0, "Tester", "test@test.com", 20);
        asistenteDAO.insertarAsistente(asistenteTemp);
        asistenteDAO.inscribirEnEvento(asistenteTemp.getId(), e1.getId(), "2026-05-01");
        asistenteDAO.eliminarInscripcion(asistenteTemp.getId(), e1.getId());
        asistenteTemp.setNombre("Tester Actualizado");
        asistenteDAO.actualizar(asistenteTemp.getId(), asistenteTemp.getNombre(),
                asistenteTemp.getEmail(), asistenteTemp.getEdad());
        asistenteDAO.eliminar(asistenteTemp.getId());
        System.out.println("CRUD asistente temporal completado.");

        System.out.println("\n=== UD7: PROYECTOS Y DESARROLLADORES ===");

        System.out.println("\n9. Número de desarrolladores por proyecto:");
        proyectoDAO.obtenerNumeroDesarrolladoresPorProyecto()
                .forEach((nombre, total) -> System.out.println("   " + nombre + " → " + total));

        System.out.println("\n10. Desarrolladores del proyecto '" + p1.getNombre() + "':");
        proyectoDAO.obtenerDesarrolladoresPorProyecto(p1.getId())
                .forEach(d -> System.out.println("   " + d));

        System.out.println("\n11. Proyectos con más de 5 desarrolladores:");
        proyectoDAO.obtenerProyectosMasDe5Desarrolladores()
                .forEach(p -> System.out.println("   " + p));

        System.out.println("\n12. Top 3 proyectos con presupuesto más alto:");
        proyectoDAO.obtenerTop3ProyectosPresupuesto()
                .forEach(p -> System.out.println("   " + p));

        System.out.println("\n13. Proyecto Python con presupuesto más bajo:");
        System.out.println("   " + proyectoDAO.obtenerProyectoMasBaratoPorLenguaje("Python"));

        System.out.println("\n14. Proyectos del desarrollador '" + d1.getNombre() + "':");
        desarrolladorDAO.obtenerProyectosDeDesarrollador(d1.getId())
                .forEach(p -> System.out.println("   " + p));

        System.out.println("\n15. Media años de experiencia: "
                + desarrolladorDAO.obtenerMediaAniosExperiencia());

        System.out.println("\n16. Desarrolladores sin proyecto asignado:");
        desarrolladorDAO.obtenerDesarrolladoresSinProyecto()
                .forEach(d -> System.out.println("   " + d));

        System.out.println("\n--- CRUD prueba Proyecto ---");
        Proyecto proyectoTemp = new Proyecto("Proyecto Test", 5000.0, "Rust");
        proyectoDAO.insertarProyecto(proyectoTemp);
        proyectoDAO.actualizar(proyectoTemp.getId(), "Proyecto Test Actualizado", 6000.0, "Rust");
        proyectoDAO.eliminar(proyectoTemp.getId());
        System.out.println("CRUD proyecto temporal completado.");

        System.out.println("\n--- CRUD prueba Desarrollador ---");
        Desarrollador devTemp = new Desarrollador("Dev Temporal", 1, 18000.0);
        desarrolladorDAO.insertarDesarrollador(devTemp);
        desarrolladorDAO.asignarDesarrollador(devTemp.getId(), p1.getId());
        desarrolladorDAO.eliminarAsignacion(devTemp.getId(), p1.getId());
        desarrolladorDAO.actualizar(devTemp.getId(),
                new Desarrollador("Dev Actualizado", 2, 19000.0));
        desarrolladorDAO.eliminar(devTemp.getId());
        System.out.println("CRUD desarrollador temporal completado.");

        emf.close();
        try {
            if (connMySQL != null) connMySQL.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}