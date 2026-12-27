
package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;

import net.senior.common.bean.ConsumerBean;
import net.senior.spring.dal.entity.Consumer;

@Component
public class ConsumerTransformer
        implements CommonTransformer<Consumer, ConsumerBean> {

    @Override
    public ConsumerBean transformFromEntityToBean(
            Consumer entity,
            String lang
    ) {
        if (entity == null) {
            return null;
        }

        ConsumerBean bean = new ConsumerBean();

        bean.setId(entity.getId());
        bean.setEmail(entity.getEmail());
        bean.setFullname(entity.getFullname());
        bean.setPhone(entity.getPhone());
        bean.setGender(entity.getGender());

        // Never expose the stored password hash.
        bean.setPassword(null);

        return bean;
    }

    @Override
    public Consumer transformFromBeanToEntity(ConsumerBean bean) {

        if (bean == null) {
            return null;
        }

        Consumer entity = new Consumer();

        entity.setEmail(bean.getEmail());
        entity.setFullname(bean.getFullname());
        entity.setPhone(bean.getPhone());
        entity.setGender(bean.getGender());

        // Password is encoded by ConsumerManager.

        return entity;
    }
}
