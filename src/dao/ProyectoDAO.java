package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Desarrollador;
import modelo.Proyecto;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProyectoDAO {
    private EntityManagerFactory emf;

    public ProyectoDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarProyecto(Proyecto p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizar(int id, String nombre, double presupuesto, String lenguajePrincipal) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Proyecto p = em.find(Proyecto.class, id);
        if (p != null) {
            p.setNombre(nombre);
            p.setPresupuesto(presupuesto);
            p.setLenguajePrincipal(lenguajePrincipal);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Proyecto p = em.find(Proyecto.class, id);
        if (p != null) {
            em.remove(p);
        }
        em.getTransaction().commit();
        em.close();
    }

    public Map<String, Long> obtenerNumeroDesarrolladoresPorProyecto() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> query = em.createQuery(
                "SELECT p.nombre, COUNT(d) FROM Proyecto p LEFT JOIN p.desarrolladores d GROUP BY p.nombre", Object[].class);
        Map<String, Long> resultado = new HashMap<>();
        for (Object[] obj : query.getResultList()) {
            resultado.put((String) obj[0], (Long) obj[1]);
        }
        em.close();
        return resultado;
    }

    public List<Desarrollador> obtenerDesarrolladoresPorProyecto(int id) {
        EntityManager em = emf.createEntityManager();
        Proyecto p = em.find(Proyecto.class, id);
        List<Desarrollador> devs = p.getDesarrolladores();
        devs.size(); // Forzar lectura de elementos antes de cerrar conexión
        em.close();
        return devs;
    }

    public List<Proyecto> obtenerProyectosMasDe5Desarrolladores() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> query = em.createQuery("SELECT p FROM Proyecto p WHERE SIZE(p.desarrolladores) > 5", Proyecto.class);
        List<Proyecto> lista = query.getResultList();
        em.close();
        return lista;
    }

    public List<Proyecto> obtenerTop3ProyectosPresupuesto() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> query = em.createQuery("SELECT p FROM Proyecto p ORDER BY p.presupuesto DESC", Proyecto.class);
        query.setMaxResults(3);
        List<Proyecto> lista = query.getResultList();
        em.close();
        return lista;
    }

    public Proyecto obtenerProyectoMasBaratoPorLenguaje(String lenguajePrincipal) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> query = em.createQuery(
                "SELECT p FROM Proyecto p WHERE p.lenguajePrincipal = :lenguaje ORDER BY p.presupuesto ASC", Proyecto.class);
        query.setParameter("lenguaje", lenguajePrincipal);
        query.setMaxResults(1);
        Proyecto p = query.getSingleResult();
        em.close();
        return p;
    }
}