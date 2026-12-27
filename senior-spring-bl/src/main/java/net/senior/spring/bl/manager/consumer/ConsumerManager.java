package net.senior.spring.bl.manager.consumer;

import net.senior.common.bean.ConsumerBean;

import java.util.List;

public interface ConsumerManager {

    // Registration
    ConsumerBean registerConsumer(ConsumerBean bean);

    // Profile management
    ConsumerBean updateConsumerProfile(ConsumerBean bean);

    // Find operations
    ConsumerBean findConsumerById(Integer consumerId);

    ConsumerBean findConsumerByEmail(String email);

    ConsumerBean findConsumerByPhone(String phone);

    // List operations
    List<ConsumerBean> findAllConsumers();

    List<ConsumerBean> findAllConsumersOrderByFullname();

    List<ConsumerBean> findConsumersByGender(String gender);

    // Search
    List<ConsumerBean> searchConsumersByFullname(String keyword);

    // Statistics
    Long countConsumers();

    net.senior.common.bean.ConsumerBean authenticateConsumer(String login, String password);
}
