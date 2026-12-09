package pl.wsei.store.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import pl.wsei.store.model.Basket;

import java.util.List;

public class BasketService {

    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("pu");

    public void buyItem(String item, int quantity) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            List<Basket> matches = em.createQuery("SELECT b FROM Basket b WHERE b.item = :item", Basket.class)
                    .setParameter("item", item)
                    .setMaxResults(1)
                    .getResultList();

            if (matches.isEmpty()) {
                Basket basket = new Basket();
                basket.setItem(item);
                basket.setQuantity(quantity);
                em.persist(basket);
            } else {
                Basket basket = matches.get(0);
                basket.setQuantity(Math.addExact(basket.getQuantity(), quantity));
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public boolean sellItem(String item, int quantity) {
        if (quantity < 1) {
            return false;
        }

        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            List<Basket> matches = em.createQuery("SELECT b FROM Basket b WHERE b.item = :item", Basket.class)
                    .setParameter("item", item)
                    .setMaxResults(1)
                    .getResultList();

            if (matches.isEmpty() || matches.get(0).getQuantity() < quantity) {
                em.getTransaction().rollback();
                return false;
            }

            Basket basket = matches.get(0);
            int remaining = basket.getQuantity() - quantity;
            if (remaining == 0) {
                em.remove(basket);
            } else {
                basket.setQuantity(remaining);
            }

            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void clearBasket() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM Basket").executeUpdate();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Basket> getAllItems() {
        EntityManager em = emf.createEntityManager();
        List<Basket> items;
        try {
            items = em.createQuery("SELECT b FROM Basket b", Basket.class).getResultList();
        } finally {
            em.close();
        }
        return items;
    }
}
