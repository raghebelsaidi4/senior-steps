package net.senior.web;

import net.senior.common.bean.ConsumerBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/consumers")
public class ConsumerServlet extends BaseCrudServlet<ConsumerBean> {
    public ConsumerServlet() { super("consumers", null); }

    @Override protected ConsumerBean newBean() { return new ConsumerBean(); }

    @Override protected List<ConsumerBean> list(Integer owner, String lang) { return gateway.findAllConsumers(); }

    @Override protected ConsumerBean find(Integer id, Integer owner, String lang) { return gateway.findConsumerById(id); }

    @Override protected void save(ConsumerBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.registerConsumer(bean);
        else gateway.updateConsumerProfile(bean);
    }
}
