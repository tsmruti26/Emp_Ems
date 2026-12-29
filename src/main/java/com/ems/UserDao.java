package com.ems;

import java.util.List;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class UserDao {
    private final SessionFactory sf;

    public UserDao(SessionFactory sf) { this.sf = sf; }

    public void save(User user) {
        sf.getCurrentSession().save(user);
    }

    public User findByLoginId(String loginId) {
        return sf.getCurrentSession()
                 .createQuery("from User where loginId = :id", User.class)
                 .setParameter("id", loginId)
                 .uniqueResult();
    }

    public List<User> findAll() {
        return sf.getCurrentSession()
                 .createQuery("from User order by id", User.class)
                 .list();
    }
}
