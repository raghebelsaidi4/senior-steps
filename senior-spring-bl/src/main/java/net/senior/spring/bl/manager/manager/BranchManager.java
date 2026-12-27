package net.senior.spring.bl.manager.manager;

import net.senior.common.bean.BranchBean;

import java.util.List;

public interface BranchManager {

    BranchBean addBranch(BranchBean branchBean, Integer providerId, String lang);

    BranchBean updateBranch(BranchBean branchBean, Integer providerId, String lang);

    void deleteBranch(Integer branchId, Integer providerId);

    BranchBean findBranchById(Integer branchId, Integer providerId, String lang);

    List<BranchBean> findAllBranches(Integer providerId, String lang);

    List<BranchBean> findBranchesByArea(Integer areaId, Integer providerId, String lang);

    List<BranchBean> searchBranches(String keyword, Integer providerId, String lang);

    Long countBranches(Integer providerId);
}