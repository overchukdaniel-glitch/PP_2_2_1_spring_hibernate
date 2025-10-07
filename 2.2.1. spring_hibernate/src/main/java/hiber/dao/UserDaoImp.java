package hiber.dao;

import hiber.model.User;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImp implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void add(User user) {
        entityManager.persist(user);
    }

    @Override
    public List<User> listUsers() {
        return entityManager.createQuery("FROM User", User.class).getResultList();
    }

    @Override
    public void deleteAllUsers() {
        entityManager.createQuery("DELETE FROM User").executeUpdate();
    }

    @Override
    public User findOwner(String carName, String carSeries) {
        return entityManager.createQuery("SELECT u FROM User u WHERE u.car.name = :carName AND u.car.series = :carSeries", User.class)
                .setParameter("carName", carName)
                .setParameter("carSeries", carSeries)
                .getSingleResult();
    }
}