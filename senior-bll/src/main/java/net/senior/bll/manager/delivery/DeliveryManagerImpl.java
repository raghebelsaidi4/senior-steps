package net.senior.bll.manager.delivery;

import net.senior.bll.exception.BusinessException;
import net.senior.bll.exception.DuplicateResourceException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.manager.delivery.DeliveryManager;
import net.senior.bll.transformer.DeliveryAreaTransformer;
import net.senior.common.bean.DeliveryAreaBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.dal.annotation.Area;
import net.senior.dal.annotation.Branch;
import net.senior.dal.annotation.DeliveryArea;
import net.senior.dal.repository.AreaRepository;
import net.senior.dal.repository.BranchRepository;
import net.senior.dal.repository.DeliveryAreaRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.util.ArrayList;
import java.util.List;

public class DeliveryManagerImpl
        implements DeliveryManager, SeniorConstant {

    private final DeliveryAreaRepository deliveryAreaRepository;
    private final BranchRepository branchRepository;
    private final AreaRepository areaRepository;

    private final DeliveryAreaTransformer transformer =
            new DeliveryAreaTransformer();

    public DeliveryManagerImpl(
            DeliveryAreaRepository deliveryAreaRepository,
            BranchRepository branchRepository,
            AreaRepository areaRepository
    ) {
        this.deliveryAreaRepository = deliveryAreaRepository;
        this.branchRepository = branchRepository;
        this.areaRepository = areaRepository;
    }

    // --------------------------------------------------
    // Add Delivery Area
    // --------------------------------------------------

    @Override
    public DeliveryAreaBean addDeliveryArea(
            DeliveryAreaBean bean,
            Integer providerId,
            String lang
    ) {

        validateBean(bean);
        validateProviderId(providerId);
        validateLanguage(lang);
        validateDeliveryValues(bean);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Branch branch = getOwnedBranch(bean.getBranchId(), providerId);

            Area area = getAreaById(bean.getAreaId());

            validateDuplicate(
                    branch.getId(),
                    area.getId()
            );

            DeliveryArea deliveryArea =
                    transformer.transformFromBeanToEntity(bean);

            deliveryArea.setBranch(branch);
            deliveryArea.setArea(area);

            deliveryAreaRepository.add(deliveryArea);

            return transformer.transformFromEntityToBean(
                    deliveryArea,
                    lang
            );
        });
    }

    // --------------------------------------------------
    // Update Delivery Area
    // --------------------------------------------------

    @Override
    public DeliveryAreaBean updateDeliveryArea(
            DeliveryAreaBean bean,
            Integer providerId,
            String lang
    ) {

        validateBean(bean);
        validateId(bean.getId());
        validateProviderId(providerId);
        validateLanguage(lang);
        validateDeliveryValues(bean);

        return HibernateConnectionManager.executeInTransaction(session -> {

            DeliveryArea deliveryArea =
                    getDeliveryAreaById(bean.getId());

            // Verify ownership through the branch.
            verifyBranchOwnership(deliveryArea, providerId);

            Branch branch = getOwnedBranch(bean.getBranchId(), providerId);

            Area area = getAreaById(bean.getAreaId());

            validateDuplicate(
                    branch.getId(),
                    area.getId(),
                    deliveryArea.getId()
            );

            deliveryArea.setBranch(branch);
            deliveryArea.setArea(area);
            deliveryArea.setDeliveryFees(bean.getDeliveryFees());
            deliveryArea.setDeliverInMinutes(
                    bean.getDeliverInMinutes()
            );

            DeliveryArea updated =
                    deliveryAreaRepository.update(deliveryArea);

            return transformer.transformFromEntityToBean(
                    updated,
                    lang
            );
        });
    }

    // --------------------------------------------------
    // Delete Delivery Area
    // --------------------------------------------------

    @Override
    public void deleteDeliveryArea(
            Integer deliveryAreaId,
            Integer providerId
    ) {

        validateId(deliveryAreaId);
        validateProviderId(providerId);

        HibernateConnectionManager.executeInTransaction(session -> {

            DeliveryArea deliveryArea =
                    getDeliveryAreaById(deliveryAreaId);

            verifyBranchOwnership(deliveryArea, providerId);

            deliveryAreaRepository.delete(deliveryAreaId);

            return null;
        });
    }

    // --------------------------------------------------
    // Find By ID
    // --------------------------------------------------

    @Override
    public DeliveryAreaBean findDeliveryAreaById(
            Integer deliveryAreaId,
            Integer providerId,
            String lang
    ) {

        validateId(deliveryAreaId);
        validateProviderId(providerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            DeliveryArea deliveryArea =
                    getDeliveryAreaById(deliveryAreaId);

            verifyBranchOwnership(deliveryArea, providerId);

            return transformer.transformFromEntityToBean(
                    deliveryArea,
                    lang
            );
        });
    }

    // --------------------------------------------------
    // Find By Branch
    // --------------------------------------------------

    @Override
    public List<DeliveryAreaBean> findDeliveryAreasByBranch(
            Integer branchId,
            Integer providerId,
            String lang
    ) {

        validateId(branchId);
        validateProviderId(providerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Branch branch = getOwnedBranch(branchId, providerId);

            List<DeliveryArea> deliveryAreas =
                    deliveryAreaRepository.findByBranchId(branch.getId());

            return transformList(deliveryAreas, lang);
        });
    }

    // --------------------------------------------------
    // Find By Area
    // --------------------------------------------------

    @Override
    public List<DeliveryAreaBean> findDeliveryAreasByArea(
            Integer areaId,
            Integer providerId,
            String lang
    ) {

        validateId(areaId);
        validateProviderId(providerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            getAreaById(areaId);

            List<DeliveryArea> deliveryAreas =
                    deliveryAreaRepository.findByAreaId(areaId);

            List<DeliveryArea> ownedAreas = new ArrayList<>();

            for (DeliveryArea deliveryArea : deliveryAreas) {

                if (isOwnedByProvider(deliveryArea, providerId)) {
                    ownedAreas.add(deliveryArea);
                }
            }

            return transformList(ownedAreas, lang);
        });
    }

    // --------------------------------------------------
    // Find All Provider Delivery Areas
    // --------------------------------------------------

    @Override
    public List<DeliveryAreaBean> findAllDeliveryAreas(
            Integer providerId,
            String lang
    ) {

        validateProviderId(providerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<DeliveryArea> allDeliveryAreas =
                    deliveryAreaRepository.findAll();

            List<DeliveryArea> ownedAreas = new ArrayList<>();

            for (DeliveryArea deliveryArea : allDeliveryAreas) {

                if (isOwnedByProvider(deliveryArea, providerId)) {
                    ownedAreas.add(deliveryArea);
                }
            }

            return transformList(ownedAreas, lang);
        });
    }

    // --------------------------------------------------
    // Count
    // --------------------------------------------------

    @Override
    public Long countDeliveryAreas(Integer providerId) {

        validateProviderId(providerId);

        return HibernateConnectionManager.executeInTransaction(session -> {

            long count = 0;

            List<Branch> branches = branchRepository.findAll();

            for (Branch branch : branches) {

                if (branch.getProvider() != null
                        && providerId.equals(branch.getProvider().getId())) {

                    count += deliveryAreaRepository
                            .countByBranchId(branch.getId());
                }
            }

            return count;
        });
    }

    @Override
    public Long countDeliveryAreasByBranch(
            Integer branchId,
            Integer providerId
    ) {

        validateId(branchId);
        validateProviderId(providerId);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Branch branch = getOwnedBranch(branchId, providerId);

            return deliveryAreaRepository.countByBranchId(branch.getId());
        });
    }

    // --------------------------------------------------
    // Private Helpers
    // --------------------------------------------------

    private Branch getOwnedBranch(
            Integer branchId,
            Integer providerId
    ) {

        validateId(branchId);

        Branch branch = branchRepository.findById(branchId);

        if (branch == null) {
            throw new ResourceNotFoundException(
                    "Branch not found with ID: " + branchId
            );
        }

        if (branch.getProvider() == null
                || !providerId.equals(branch.getProvider().getId())) {

            throw new BusinessException(
                    "You are not allowed to manage this branch."
            );
        }

        return branch;
    }

    private Area getAreaById(Integer areaId) {

        validateId(areaId);

        Area area = areaRepository.findById(areaId);

        if (area == null) {
            throw new ResourceNotFoundException(
                    "Area not found with ID: " + areaId
            );
        }

        return area;
    }

    private DeliveryArea getDeliveryAreaById(Integer id) {

        DeliveryArea deliveryArea =
                deliveryAreaRepository.findById(id);

        if (deliveryArea == null) {
            throw new ResourceNotFoundException(
                    "Delivery area not found with ID: " + id
            );
        }

        return deliveryArea;
    }

    private void verifyBranchOwnership(
            DeliveryArea deliveryArea,
            Integer providerId
    ) {

        if (deliveryArea.getBranch() == null
                || deliveryArea.getBranch().getProvider() == null
                || !providerId.equals(
                deliveryArea.getBranch().getProvider().getId()
        )) {

            throw new BusinessException(
                    "You are not allowed to manage this delivery area."
            );
        }
    }

    private boolean isOwnedByProvider(
            DeliveryArea deliveryArea,
            Integer providerId
    ) {

        return deliveryArea.getBranch() != null
                && deliveryArea.getBranch().getProvider() != null
                && providerId.equals(
                deliveryArea.getBranch().getProvider().getId()
        );
    }

    private void validateDuplicate(
            Integer branchId,
            Integer areaId
    ) {

        validateDuplicate(branchId, areaId, null);
    }

    private void validateDuplicate(
            Integer branchId,
            Integer areaId,
            Integer currentDeliveryAreaId
    ) {

        List<DeliveryArea> existing =
                deliveryAreaRepository.findByBranchIdAndAreaId(
                        branchId,
                        areaId
                );

        for (DeliveryArea item : existing) {

            if (!item.getId().equals(currentDeliveryAreaId)) {
                throw new DuplicateResourceException(
                        "This branch already delivers to this area."
                );
            }
        }
    }

    private List<DeliveryAreaBean> transformList(
            List<DeliveryArea> deliveryAreas,
            String lang
    ) {

        List<DeliveryAreaBean> beans = new ArrayList<>();

        if (deliveryAreas == null) {
            return beans;
        }

        for (DeliveryArea deliveryArea : deliveryAreas) {

            beans.add(
                    transformer.transformFromEntityToBean(
                            deliveryArea,
                            lang
                    )
            );
        }

        return beans;
    }

    private void validateBean(DeliveryAreaBean bean) {

        if (bean == null) {
            throw new ValidationException(
                    "Delivery area data is required."
            );
        }

        validateId(bean.getBranchId());
        validateId(bean.getAreaId());
    }

    private void validateDeliveryValues(DeliveryAreaBean bean) {

        if (bean.getDeliveryFees() == null
                || bean.getDeliveryFees() < 0) {

            throw new ValidationException(
                    "Delivery fees must be zero or greater."
            );
        }

        if (bean.getDeliverInMinutes() == null
                || bean.getDeliverInMinutes() <= 0) {

            throw new ValidationException(
                    "Delivery time must be greater than zero."
            );
        }
    }

    private void validateId(Integer id) {

        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID.");
        }
    }

    private void validateProviderId(Integer providerId) {

        validateId(providerId);
    }

    private void validateLanguage(String lang) {

        if (!LANG_AR.equals(lang) && !LANG_EN.equals(lang)) {
            throw new ValidationException(
                    "Unsupported language. Use ar or en."
            );
        }
    }
}
