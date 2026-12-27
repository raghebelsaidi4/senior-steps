package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.AdminUser;
import org.hibernate.Session;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class AdminUserRepository extends AbstractEntityRepository<AdminUser> {

    public AdminUserRepository() {
        super(AdminUser.class);
    }

    // Find AdminUser by username
    public AdminUser findByUsername(String username) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<AdminUser> criteria =
                builder.createQuery(AdminUser.class);

        Root<AdminUser> root = criteria.from(AdminUser.class);

        criteria.select(root)
                .where(builder.equal(root.get("username"), username));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find AdminUser by username and password
    public AdminUser findByUsernameAndPassword(
            String username, String password) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<AdminUser> criteria =
                builder.createQuery(AdminUser.class);

        Root<AdminUser> root = criteria.from(AdminUser.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(root.get("username"), username),
                                builder.equal(root.get("password"), password)
                        )
                );

        return session.createQuery(criteria).uniqueResult();
    }

    // Find all active AdminUsers
    public List<AdminUser> findAllActive() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<AdminUser> criteria =
                builder.createQuery(AdminUser.class);

        Root<AdminUser> root = criteria.from(AdminUser.class);

        criteria.select(root)
                .where(builder.isTrue(root.get("active")));

        return session.createQuery(criteria).getResultList();
    }

    // Find AdminUsers by active status
    public List<AdminUser> findByActive(Boolean active) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<AdminUser> criteria =
                builder.createQuery(AdminUser.class);

        Root<AdminUser> root = criteria.from(AdminUser.class);

        criteria.select(root)
                .where(builder.equal(root.get("active"), active));

        return session.createQuery(criteria).getResultList();
    }

    // Search AdminUsers by username
    public List<AdminUser> searchByUsername(String username) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<AdminUser> criteria =
                builder.createQuery(AdminUser.class);

        Root<AdminUser> root = criteria.from(AdminUser.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("username")),
                                "%" + username.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Count all AdminUsers
    public Long count() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<AdminUser> root = criteria.from(AdminUser.class);

        criteria.select(builder.count(root));

        return session.createQuery(criteria).getSingleResult();
    }

    // Activate or deactivate AdminUser
    public int updateActiveStatus(Integer id, Boolean active) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaUpdate<AdminUser> criteria =
                builder.createCriteriaUpdate(AdminUser.class);

        Root<AdminUser> root = criteria.from(AdminUser.class);

        criteria.set(root.get("active"), active);

        criteria.where(builder.equal(root.get("id"), id));

        return session.createMutationQuery(criteria).executeUpdate();
    }
}
