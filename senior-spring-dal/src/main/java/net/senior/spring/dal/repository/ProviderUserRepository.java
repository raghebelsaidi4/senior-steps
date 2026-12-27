package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.Branch;
import net.senior.spring.dal.entity.Provider;
import net.senior.spring.dal.entity.ProviderUser;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class ProviderUserRepository extends AbstractEntityRepository<ProviderUser> {

    public ProviderUserRepository() {
        super(ProviderUser.class);
    }

    // Find provider user by username
    public ProviderUser findByUsername(String username) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(builder.equal(root.get("username"), username));

        return getCurrentSession()
                .createQuery(query)
                .uniqueResult();
    }

    // Search provider users by username
    public List<ProviderUser> searchByUsername(String keyword) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("username")),
                                "%" + keyword.toLowerCase() + "%"
                        )
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find provider users by active status
    public List<ProviderUser> findByActive(Boolean active) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(builder.equal(root.get("active"), active));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all active provider users
    public List<ProviderUser> findAllActive() {
        return findByActive(true);
    }

    // Find all inactive provider users
    public List<ProviderUser> findAllInactive() {
        return findByActive(false);
    }

    // Find provider users by provider
    public List<ProviderUser> findByProvider(Provider provider) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(builder.equal(root.get("provider"), provider));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find provider users by provider ID
    public List<ProviderUser> findByProviderId(Integer providerId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(builder.equal(root.get("provider").get("id"), providerId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find provider users by branch
    public List<ProviderUser> findByBranch(Branch branch) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(builder.equal(root.get("branch"), branch));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find provider users by branch ID
    public List<ProviderUser> findByBranchId(Integer branchId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(builder.equal(root.get("branch").get("id"), branchId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find provider users by provider ID and active status
    public List<ProviderUser> findByProviderIdAndActive(
            Integer providerId,
            Boolean active
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(
                        builder.equal(root.get("provider").get("id"), providerId),
                        builder.equal(root.get("active"), active)
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find provider users by branch ID and active status
    public List<ProviderUser> findByBranchIdAndActive(
            Integer branchId,
            Boolean active
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(
                        builder.equal(root.get("branch").get("id"), branchId),
                        builder.equal(root.get("active"), active)
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find provider user by username and provider ID
    public List<ProviderUser> findByUsernameAndProviderId(
            String username,
            Integer providerId
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<ProviderUser> query = builder.createQuery(ProviderUser.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(root)
                .where(
                        builder.equal(root.get("username"), username),
                        builder.equal(root.get("provider").get("id"), providerId)
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Update provider user's active status
    public int updateActiveStatus(Integer userId, Boolean active) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaUpdate<ProviderUser> update =
                builder.createCriteriaUpdate(ProviderUser.class);

        Root<ProviderUser> root = update.from(ProviderUser.class);

        update.set(root.get("active"), active)
                .where(builder.equal(root.get("id"), userId));

        return getCurrentSession()
                .createMutationQuery(update)
                .executeUpdate();
    }

    // Count all provider users
    public Long count() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(builder.count(root));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count provider users by provider ID
    public Long countByProviderId(Integer providerId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("provider").get("id"), providerId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count provider users by branch ID
    public Long countByBranchId(Integer branchId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("branch").get("id"), branchId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count provider users by active status
    public Long countByActive(Boolean active) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<ProviderUser> root = query.from(ProviderUser.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("active"), active));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }
}
