package net.senior.web;

import net.senior.common.bean.BranchBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/branches")
public class BranchServlet extends BaseCrudServlet<BranchBean> {
    public BranchServlet() { super("branches", "providerId"); }

    @Override protected BranchBean newBean() { return new BranchBean(); }

    @Override protected List<BranchBean> list(Integer owner, String lang) { return gateway.findAllBranches(owner, lang); }

    @Override protected BranchBean find(Integer id, Integer owner, String lang) { return gateway.findBranchById(id, owner, lang); }

    @Override protected void save(BranchBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addBranch(bean, owner, lang);
        else gateway.updateBranch(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteBranch(id, owner); }
}
