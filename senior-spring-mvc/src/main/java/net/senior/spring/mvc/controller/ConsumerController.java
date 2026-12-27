package net.senior.spring.mvc.controller;

import net.senior.common.bean.ConsumerBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/consumers")
public class ConsumerController extends CrudController<ConsumerBean> {
    public ConsumerController() { super("consumers", null); }

    @Override protected ConsumerBean newBean() { return new ConsumerBean(); }

    @Override protected List<ConsumerBean> list(Integer owner, String lang) { return gateway.findAllConsumers(); }

    @Override protected ConsumerBean find(Integer id, Integer owner, String lang) { return gateway.findConsumerById(id); }

    @Override protected void save(ConsumerBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.registerConsumer(bean);
        else gateway.updateConsumerProfile(bean);
    }
}
