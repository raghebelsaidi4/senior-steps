package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.Area;
import net.senior.spring.dal.entity.Branch;
import net.senior.spring.dal.entity.DeliveryArea;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class DeliveryAreaRepository extends AbstractEntityRepository<DeliveryArea> {

    public DeliveryAreaRepository() {
        super(DeliveryArea.class);
    }

    // Find delivery areas by branch
    public List<DeliveryArea> findByBranch(Branch branch) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(builder.equal(root.get("branch"), branch));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas by branch ID
    public List<DeliveryArea> findByBranchId(Integer branchId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(builder.equal(root.get("branch").get("id"), branchId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas by area
    public List<DeliveryArea> findByArea(Area area) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(builder.equal(root.get("area"), area));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas by area ID
    public List<DeliveryArea> findByAreaId(Integer areaId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(builder.equal(root.get("area").get("id"), areaId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas by branch ID and area ID
    public List<DeliveryArea> findByBranchIdAndAreaId(
            Integer branchId,
            Integer areaId
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(
                        builder.equal(root.get("branch").get("id"), branchId),
                        builder.equal(root.get("area").get("id"), areaId)
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas by delivery fees
    public List<DeliveryArea> findByDeliveryFees(Float deliveryFees) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(builder.equal(root.get("deliveryFees"), deliveryFees));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas with delivery fees less than or equal to a value
    public List<DeliveryArea> findByMaxDeliveryFees(Float maxFees) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(builder.le(root.get("deliveryFees"), maxFees));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas by maximum delivery time
    public List<DeliveryArea> findByMaxDeliveryTime(Integer maxMinutes) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .where(builder.le(root.get("deliverInMinutes"), maxMinutes));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas ordered by delivery fees
    public List<DeliveryArea> findAllOrderByDeliveryFees() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .orderBy(builder.asc(root.get("deliveryFees")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find delivery areas ordered by delivery time
    public List<DeliveryArea> findAllOrderByDeliveryTime() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<DeliveryArea> query = builder.createQuery(DeliveryArea.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(root)
                .orderBy(builder.asc(root.get("deliverInMinutes")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Count all delivery areas
    public Long count() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(builder.count(root));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count delivery areas by branch ID
    public Long countByBranchId(Integer branchId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("branch").get("id"), branchId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count delivery areas by area ID
    public Long countByAreaId(Integer areaId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<DeliveryArea> root = query.from(DeliveryArea.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("area").get("id"), areaId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }
}
