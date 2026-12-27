package net.senior.spring.bl.manager.manager;

import net.senior.spring.bl.exception.BusinessException;
import net.senior.spring.bl.exception.ResourceNotFoundException;
import net.senior.spring.bl.exception.ValidationException;
import net.senior.spring.bl.transformer.BranchTransformer;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import net.senior.common.bean.BranchBean;
import net.senior.spring.dal.entity.Area;
import net.senior.spring.dal.entity.Branch;
import net.senior.spring.dal.entity.Provider;
import net.senior.spring.dal.repository.AreaRepository;
import net.senior.spring.dal.repository.BranchRepository;
import net.senior.spring.dal.repository.ProviderRepository;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import static net.senior.common.constant.SeniorConstant.LANG_AR;
import static net.senior.common.constant.SeniorConstant.LANG_EN;


@Service
@Transactional
public class BranchManagerImpl implements BranchManager {

    private final BranchRepository branchRepository;
    private final AreaRepository areaRepository;
    private final ProviderRepository providerRepository;

    private final BranchTransformer branchTransformer;

    @Autowired
    public BranchManagerImpl(
            BranchRepository branchRepository,
            AreaRepository areaRepository,
            ProviderRepository providerRepository,
            BranchTransformer branchTransformer
    ) {
        this.branchRepository = branchRepository;
        this.areaRepository = areaRepository;
        this.providerRepository = providerRepository;
        this.branchTransformer = branchTransformer;
    }


    // =========================
    // ADD
    // =========================

    @Override
    public BranchBean addBranch(
            BranchBean branchBean,
            Integer providerId,
            String lang) {

        validateLanguage(lang);
        validateProviderId(providerId);
        validateBranchBean(branchBean);

        Provider provider = getProvider(providerId);
        Area area = getArea(branchBean.getAreaId());

        Branch branch = branchTransformer
                .transformFromBeanToEntity(branchBean);

        branch.setPhone(branchBean.getPhone().trim());
        branch.setArea(area);
        branch.setProvider(provider);

        Branch savedBranch = branchRepository.add(branch);

        return branchTransformer
                .transformFromEntityToBean(savedBranch, lang);
    }

    // =========================
    // UPDATE
    // =========================

    @Override
    public BranchBean updateBranch(
            BranchBean branchBean,
            Integer providerId,
            String lang) {

        validateLanguage(lang);
        validateProviderId(providerId);
        validateBranchBean(branchBean);

        if (branchBean.getId() == null || branchBean.getId() <= 0) {
            throw new ValidationException("Branch ID is required");
        }

        Branch existingBranch = getOwnedBranch(
                branchBean.getId(),
                providerId
        );

        Area area = getArea(branchBean.getAreaId());

        existingBranch.setNameAr(normalize(branchBean.getNameAr()));
        existingBranch.setNameEn(normalize(branchBean.getNameEn()));
        existingBranch.setPhone(branchBean.getPhone().trim());

        existingBranch.setLat(branchBean.getLat());
        existingBranch.setLng(branchBean.getLng());

        existingBranch.setOpenAt(branchBean.getOpenAt());
        existingBranch.setCloseAt(branchBean.getCloseAt());

        existingBranch.setArea(area);

        // Keep the original Provider.
        // Never take ownership from BranchBean.

        Branch updatedBranch = branchRepository.update(existingBranch);

        return branchTransformer
                .transformFromEntityToBean(updatedBranch, lang);
    }

    // =========================
    // DELETE
    // =========================

    @Override
    public void deleteBranch(Integer branchId, Integer providerId) {

        validateProviderId(providerId);

        Branch branch = getOwnedBranch(branchId, providerId);

        if (!branch.getDeliveryAreas().isEmpty()) {
            throw new BusinessException(
                    "Cannot delete branch because it has delivery areas"
            );
        }

        if (!branch.getProviderUsers().isEmpty()) {
            throw new BusinessException(
                    "Cannot delete branch because it has provider users"
            );
        }

        if (!branch.getOrders().isEmpty()) {
            throw new BusinessException(
                    "Cannot delete branch because it has orders"
            );
        }

        branchRepository.delete(branchId);
    }

    // =========================
    // FIND BY ID
    // =========================

    @Override
    @Transactional(readOnly = true)
    public BranchBean findBranchById(
            Integer branchId,
            Integer providerId,
            String lang) {

        validateLanguage(lang);
        validateProviderId(providerId);

        Branch branch = getOwnedBranch(branchId, providerId);

        return branchTransformer
                .transformFromEntityToBean(branch, lang);
    }

    // =========================
    // FIND ALL
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<BranchBean> findAllBranches(
            Integer providerId,
            String lang) {

        validateLanguage(lang);
        validateProviderId(providerId);
        getProvider(providerId);

        return findOwnedBranches(providerId)
                .stream()
                .sorted(getBranchComparator(lang))
                .map(branch -> branchTransformer
                        .transformFromEntityToBean(branch, lang))
                .collect(Collectors.toList());
    }

    // =========================
    // FIND BY AREA
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<BranchBean> findBranchesByArea(
            Integer areaId,
            Integer providerId,
            String lang) {

        validateLanguage(lang);
        validateProviderId(providerId);

        if (areaId == null || areaId <= 0) {
            throw new ValidationException("Area ID is required");
        }

        getProvider(providerId);
        getArea(areaId);

        return findOwnedBranches(providerId)
                .stream()
                .filter(branch ->
                        branch.getArea() != null
                                && areaId.equals(branch.getArea().getId()))
                .sorted(getBranchComparator(lang))
                .map(branch -> branchTransformer
                        .transformFromEntityToBean(branch, lang))
                .collect(Collectors.toList());
    }

    // =========================
    // SEARCH
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<BranchBean> searchBranches(
            String keyword,
            Integer providerId,
            String lang) {

        validateLanguage(lang);
        validateProviderId(providerId);
        getProvider(providerId);

        if (keyword == null || keyword.trim().isEmpty()) {
            return findOwnedBranches(providerId)
                    .stream()
                    .sorted(getBranchComparator(lang))
                    .map(branch -> branchTransformer
                            .transformFromEntityToBean(branch, lang))
                    .collect(Collectors.toList());
        }

        String normalizedKeyword = keyword.trim().toLowerCase(Locale.ROOT);

        return findOwnedBranches(providerId)
                .stream()
                .filter(branch -> matchesSearch(branch, normalizedKeyword))
                .sorted(getBranchComparator(lang))
                .map(branch -> branchTransformer
                        .transformFromEntityToBean(branch, lang))
                .collect(Collectors.toList());
    }

    // =========================
    // COUNT
    // =========================

    @Override
    @Transactional(readOnly = true)
    public Long countBranches(Integer providerId) {

        validateProviderId(providerId);
        getProvider(providerId);

        return (long) findOwnedBranches(providerId).size();
    }

    // =========================
    // PRIVATE HELPERS
    // =========================

    private Provider getProvider(Integer providerId) {

        Provider provider = providerRepository.findById(providerId);

        if (provider == null) {
            throw new ResourceNotFoundException("Provider not found");
        }

        return provider;
    }

    private Area getArea(Integer areaId) {

        if (areaId == null || areaId <= 0) {
            throw new ValidationException("Area ID is required");
        }

        Area area = areaRepository.findById(areaId);

        if (area == null) {
            throw new ResourceNotFoundException("Area not found");
        }

        return area;
    }

    private Branch getOwnedBranch(Integer branchId, Integer providerId) {

        if (branchId == null || branchId <= 0) {
            throw new ValidationException("Branch ID is required");
        }

        Branch branch = branchRepository.findById(branchId);

        if (branch == null
                || branch.getProvider() == null
                || !providerId.equals(branch.getProvider().getId())) {

            throw new ResourceNotFoundException("Branch not found");
        }

        return branch;
    }

    private List<Branch> findOwnedBranches(Integer providerId) {

        return branchRepository.findAll()
                .stream()
                .filter(branch ->
                        branch.getProvider() != null
                                && providerId.equals(branch.getProvider().getId()))
                .collect(Collectors.toList());
    }

    private boolean matchesSearch(Branch branch, String keyword) {

        return contains(branch.getNameAr(), keyword)
                || contains(branch.getNameEn(), keyword)
                || contains(branch.getPhone(), keyword)
                || (branch.getArea() != null
                && (contains(branch.getArea().getNameAr(), keyword)
                || contains(branch.getArea().getNameEn(), keyword)));
    }

    private boolean contains(String value, String keyword) {

        return value != null
                && value.toLowerCase(Locale.ROOT).contains(keyword);
    }

    private Comparator<Branch> getBranchComparator(String lang) {

        return Comparator.comparing(
                branch -> LANG_AR.equals(lang)
                        ? branch.getNameAr()
                        : branch.getNameEn(),
                Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
        );
    }

    private void validateBranchBean(BranchBean bean) {

        if (bean == null) {
            throw new ValidationException("Branch data is required");
        }

        if (isBlank(bean.getNameAr()) && isBlank(bean.getNameEn())) {
            throw new ValidationException(
                    "At least one branch name is required"
            );
        }

        if (isBlank(bean.getPhone())) {
            throw new ValidationException("Branch phone is required");
        }

        if (bean.getLat() == null || bean.getLng() == null) {
            throw new ValidationException(
                    "Branch latitude and longitude are required"
            );
        }

        if (bean.getLat().compareTo(BigDecimal.valueOf(-90)) < 0
                || bean.getLat().compareTo(BigDecimal.valueOf(90)) > 0) {
            throw new ValidationException("Invalid latitude");
        }

        if (bean.getLng().compareTo(BigDecimal.valueOf(-180)) < 0
                || bean.getLng().compareTo(BigDecimal.valueOf(180)) > 0) {
            throw new ValidationException("Invalid longitude");
        }

        if (bean.getAreaId() == null || bean.getAreaId() <= 0) {
            throw new ValidationException("Area ID is required");
        }
    }

    private void validateProviderId(Integer providerId) {

        if (providerId == null || providerId <= 0) {
            throw new ValidationException("Provider ID is required");
        }
    }

    private void validateLanguage(String lang) {

        if (!LANG_AR.equals(lang) && !LANG_EN.equals(lang)) {
            throw new ValidationException("Unsupported language");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String normalize(String value) {
        return value == null || value.trim().isEmpty()
                ? null
                : value.trim();
    }
}