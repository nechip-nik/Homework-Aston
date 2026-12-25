package intensive2.homework2.dao;

import intensive2.homework2.entity.User;
import intensive2.homework2.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class UserDAOImpl implements UserDAO {

    private static final Logger logger = LoggerFactory.getLogger(UserDAOImpl.class);
    private final SessionFactory sessionFactory;

    public UserDAOImpl() {
        this.sessionFactory = HibernateUtil.getSessionFactory();
    }

    @Override
    public void create(User user) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(user);
            tx.commit();
            logger.info("Пользователь создан: {}", user);
        } catch (ConstraintViolationException e) {
            rollback(tx);
            logger.error("Нарушение ограничения при создании пользователя: {}", e.getMessage());
            throw new RuntimeException("Пользователь с таким email уже существует", e);
        } catch (Exception e) {
            rollback(tx);
            logger.error("Ошибка при создании пользователя", e);
            throw new RuntimeException("Не удалось создать пользователя", e);
        }
    }

    @Override
    public User findById(int id) {
        try (Session session = sessionFactory.openSession()) {
            User user = session.get(User.class, id);
            if (user != null) {
                logger.info("Пользователь найден: id={}", id);
            } else {
                logger.info("Пользователь с id={} не найден", id);
            }
            return user;
        } catch (Exception e) {
            logger.error("Ошибка при поиске пользователя id={}", id, e);
            throw new RuntimeException("Не удалось найти пользователя", e);
        }
    }

    @Override
    public List<User> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from User", User.class).list();
        } catch (Exception e) {
            logger.error("Ошибка при получении списка пользователей", e);
            throw new RuntimeException("Не удалось получить список пользователей", e);
        }
    }

    @Override
    public void update(User user) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.merge(user);
            tx.commit();
            logger.info("Пользователь обновлён: {}", user);
        } catch (Exception e) {
            rollback(tx);
            logger.error("Ошибка при обновлении пользователя", e);
            throw new RuntimeException("Не удалось обновить пользователя", e);
        }
    }

    @Override
    public void delete(int id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            User user = session.get(User.class, id);
            if (user != null) {
                session.remove(user);
                tx.commit();
                logger.info("Пользователь удалён: id={}", id);
            } else {
                logger.warn("Пользователь с id={} не найден, удаление пропущено", id);
            }
        } catch (Exception e) {
            rollback(tx);
            logger.error("Ошибка при удалении пользователя id={}", id, e);
            throw new RuntimeException("Не удалось удалить пользователя", e);
        }
    }

    private void rollback(Transaction tx) {
        if (tx != null && tx.isActive()) {
            try {
                tx.rollback();
            } catch (Exception e) {
                logger.error("Ошибка при откате транзакции", e);
            }
        }
    }
}
