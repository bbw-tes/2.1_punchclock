package ch.zli.m223.service;

import ch.zli.m223.model.Category;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class CategoryService {

    @PersistenceContext
    EntityManager em;

    public List<Category> findAll() {
        return em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
    }

    public Category findById(Long id) {
        return em.find(Category.class, id);
    }

    @Transactional
    public Category create(Category c) {
        em.persist(c);
        return c;
    }

    @Transactional
    public Category update(Long id, Category data) {
        Category c = em.find(Category.class, id);
        c.setTitle(data.getTitle());
        return c;
    }

    @Transactional
    public boolean delete(Long id) {
        Category c = em.find(Category.class, id);
        if (c == null) {
            return false;
        }
        em.remove(c);
        return true;
    }
}
