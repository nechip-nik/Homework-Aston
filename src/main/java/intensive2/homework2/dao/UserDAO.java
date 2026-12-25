package intensive2.homework2.dao;

import intensive2.homework2.entity.User;

import java.util.List;

public interface UserDAO {
    void create(User user);

    User findById(int id);

    List<User> findAll();

    void update(User user);

    void delete(int id);
}
