package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Desarrollador;
import modelo.Proyecto;
import java.util.List;

public class DesarrolladorDAO {
    private EntityManagerFactory emf;

    public DesarrolladorDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarDesarrollador(Desarrollador d) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(d);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizar(int id, Desarrollador d) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador encontrado = em.find(Desarrollador.class, id);
        if (encontrado != null) {
            encontrado.setNombre(d.getNombre());
            encontrado.setAnyosExperiencia(d.getAnyosExperiencia());
            encontrado.setSalario(d.getSalario());
        }
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador encontrado = em.find(Desarrollador.class, id);
        if (encontrado != null) {
            em.remove(encontrado);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void asignarDesarrollador(int idDesarrollador, int idProyecto) {
        EntityManager em = emf.createEntityManager();
        Desarrollador d = em.find(Desarrollador.class, idDesarrollador);
        Proyecto p = em.find(Proyecto.class, idProyecto);
        if (d != null && p != null) {
            em.getTransaction().begin();
            p.getDesarrolladores().add(d);
            d.getProyectos().add(p);
            em.getTransaction().commit();
        }
        em.close();
    }

    public void eliminarAsignacion(int idDesarrollador, int idProyecto) {
        EntityManager em = emf.createEntityManager();
        Desarrollador d = em.find(Desarrollador.class, idDesarrollador);
        Proyecto p = em.find(Proyecto.class, idProyecto);
        if (d != null && p != null) {
            em.getTransaction().begin();
            p.getDesarrolladores().remove(d);
            d.getProyectos().remove(p);
            em.getTransaction().commit();
        }
        em.close();
    }

    public List<Proyecto> obtenerProyectosDeDesarrollador(int id) {
        EntityManager em = emf.createEntityManager();
        Desarrollador d = em.find(Desarrollador.class, id);
        List<Proyecto> lista = d.getProyectos();
        lista.size();
        em.close();
        return lista;
    }

    public double obtenerMediaAniosExperiencia() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> query = em.createQuery("SELECT AVG(d.anyosExperiencia) FROM Desarrollador d", Double.class);
        double media = query.getSingleResult();
        em.close();
        return media;
    }

    public List<Desarrollador> obtenerDesarrolladoresSinProyecto() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Desarrollador> query = em.createQuery(
                "SELECT d FROM Desarrollador d WHERE d.proyectos IS EMPTY", Desarrollador.class);
        List<Desarrollador> lista = query.getResultList();
        em.close();
        return lista;
    }
}