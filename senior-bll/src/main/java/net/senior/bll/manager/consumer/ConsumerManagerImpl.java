package net.senior.bll.manager.consumer;

import net.senior.bll.exception.BusinessException;
import net.senior.bll.exception.DuplicateResourceException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.manager.consumer.ConsumerManager;
import net.senior.bll.transformer.ConsumerTransformer;
import net.senior.common.bean.ConsumerBean;
import net.senior.dal.annotation.Consumer;
import net.senior.dal.repository.ConsumerRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ConsumerManagerImpl implements ConsumerManager {

    private final ConsumerRepository consumerRepository;
    private final ConsumerTransformer consumerTransformer;
    //private final PasswordEncoder passwordEncoder;

    private static final int MIN_PASSWORD_LENGTH = 8;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public ConsumerManagerImpl(
            ConsumerRepository consumerRepository
            //PasswordEncoder passwordEncoder
    ) {
        this.consumerRepository = consumerRepository;
        //this.passwordEncoder = passwordEncoder;
        this.consumerTransformer = new ConsumerTransformer();
    }

    // --------------------------------------------------
    // Registration
    // --------------------------------------------------

    @Override
    public ConsumerBean registerConsumer(ConsumerBean bean) {

        validateRegistration(bean);

        return HibernateConnectionManager.executeInTransaction(session -> {

            String email = normalize(bean.getEmail());
            String phone = normalize(bean.getPhone());

            validateUniqueEmail(email, null);
            validateUniquePhone(phone, null);

            Consumer consumer =
                    consumerTransformer.transformFromBeanToEntity(bean);

            consumer.setEmail(email);
            consumer.setPhone(phone);
if (bean.getPassword() == null || bean.getPassword().length() < 8) {
                throw new net.senior.bll.exception.ValidationException("Password must contain at least 8 characters");
            }
            consumer.setPassword(net.senior.bll.security.PasswordHasher.hash(bean.getPassword()));

            consumerRepository.add(consumer);

            return consumerTransformer.transformFromEntityToBean(
                    consumer,
                    null
            );
        });
    }

    // --------------------------------------------------
    // Profile Update
    // --------------------------------------------------

    @Override
    public ConsumerBean updateConsumerProfile(ConsumerBean bean) {

        validateProfile(bean);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Consumer consumer = getConsumerById(bean.getId());

            String email = normalize(bean.getEmail());
            String phone = normalize(bean.getPhone());

            validateUniqueEmail(email, consumer.getId());
            validateUniquePhone(phone, consumer.getId());

            consumer.setEmail(email);
            consumer.setFullname(normalize(bean.getFullname()));
            consumer.setPhone(phone);
            consumer.setGender(bean.getGender().trim());

//            // Update password only when a new password is provided.
if (bean.getPassword() != null && !bean.getPassword().isEmpty()) {
                if (bean.getPassword().length() < 8) {
                    throw new net.senior.bll.exception.ValidationException("Password must contain at least 8 characters");
                }
                consumer.setPassword(net.senior.bll.security.PasswordHasher.hash(bean.getPassword()));
            }

            Consumer updatedConsumer =
                    consumerRepository.update(consumer);

            return consumerTransformer.transformFromEntityToBean(
                    updatedConsumer,
                    null
            );
        });
    }

    // --------------------------------------------------
    // Find Operations
    // --------------------------------------------------

    @Override
    public ConsumerBean findConsumerById(Integer consumerId) {

        validateId(consumerId);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Consumer consumer = getConsumerById(consumerId);

            return consumerTransformer.transformFromEntityToBean(
                    consumer,
                    null
            );
        });
    }

    @Override
    public ConsumerBean findConsumerByEmail(String email) {

        validateRequired(email, "Email is required.");

        return HibernateConnectionManager.executeInTransaction(session -> {

            Consumer consumer = consumerRepository.findByEmail(
                    normalize(email)
            );

            if (consumer == null) {
                throw new ResourceNotFoundException(
                        "Consumer not found with email: " + email
                );
            }

            return consumerTransformer.transformFromEntityToBean(
                    consumer,
                    null
            );
        });
    }

    @Override
    public ConsumerBean findConsumerByPhone(String phone) {

        validateRequired(phone, "Phone is required.");

        return HibernateConnectionManager.executeInTransaction(session -> {

            Consumer consumer = consumerRepository.findByPhone(
                    normalize(phone)
            );

            if (consumer == null) {
                throw new ResourceNotFoundException(
                        "Consumer not found with phone: " + phone
                );
            }

            return consumerTransformer.transformFromEntityToBean(
                    consumer,
                    null
            );
        });
    }

    // --------------------------------------------------
    // List Operations
    // --------------------------------------------------

    @Override
    public List<ConsumerBean> findAllConsumers() {

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<Consumer> consumers = consumerRepository.findAll();

            return transformConsumers(consumers);
        });
    }

    @Override
    public List<ConsumerBean> findAllConsumersOrderByFullname() {

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<Consumer> consumers =
                    consumerRepository.findAllOrderByFullname();

            return transformConsumers(consumers);
        });
    }

    @Override
    public List<ConsumerBean> findConsumersByGender(String gender) {

        validateRequired(gender, "Gender is required.");

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<Consumer> consumers =
                    consumerRepository.findByGender(gender.trim());

            return transformConsumers(consumers);
        });
    }

    // --------------------------------------------------
    // Search
    // --------------------------------------------------

    @Override
    public List<ConsumerBean> searchConsumersByFullname(String keyword) {

        validateRequired(keyword, "Search keyword is required.");

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<Consumer> consumers =
                    consumerRepository.searchByFullname(keyword.trim());

            return transformConsumers(consumers);
        });
    }

    // --------------------------------------------------
    // Statistics
    // --------------------------------------------------

    @Override
    public Long countConsumers() {

        return HibernateConnectionManager.executeInTransaction(session ->
                consumerRepository.count()
        );
    }

    // --------------------------------------------------
    // Private Helper Methods
    // --------------------------------------------------

    private Consumer getConsumerById(Integer consumerId) {

        Consumer consumer = consumerRepository.findById(consumerId);

        if (consumer == null) {
            throw new ResourceNotFoundException(
                    "Consumer not found with ID: " + consumerId
            );
        }

        return consumer;
    }

    private List<ConsumerBean> transformConsumers(
            List<Consumer> consumers
    ) {

        List<ConsumerBean> beans = new ArrayList<>();

        if (consumers == null) {
            return beans;
        }

        for (Consumer consumer : consumers) {

            beans.add(
                    consumerTransformer.transformFromEntityToBean(
                            consumer,
                            null
                    )
            );
        }

        return beans;
    }

    private void validateRegistration(ConsumerBean bean) {

        if (bean == null) {
            throw new ValidationException(
                    "Consumer data is required."
            );
        }

        validateRequired(bean.getEmail(), "Email is required.");
        validateRequired(bean.getPassword(), "Password is required.");
        validateRequired(bean.getGender(), "Gender is required.");

        validateEmail(bean.getEmail());
        validatePassword(bean.getPassword());
    }

    private void validateProfile(ConsumerBean bean) {

        if (bean == null) {
            throw new ValidationException(
                    "Consumer data is required."
            );
        }

        validateId(bean.getId());

        validateRequired(bean.getEmail(), "Email is required.");
        validateRequired(bean.getGender(), "Gender is required.");

        validateEmail(bean.getEmail());

        if (bean.getPassword() != null
                && !bean.getPassword().isBlank()) {

            validatePassword(bean.getPassword());
        }
    }

    private void validateEmail(String email) {

        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new ValidationException(
                    "Invalid email format."
            );
        }
    }

    private void validatePassword(String password) {

        if (password == null
                || password.trim().length() < MIN_PASSWORD_LENGTH) {

            throw new ValidationException(
                    "Password must contain at least "
                            + MIN_PASSWORD_LENGTH + " characters."
            );
        }
    }

    private void validateId(Integer id) {

        if (id == null || id <= 0) {
            throw new ValidationException(
                    "Invalid consumer ID."
            );
        }
    }

    private void validateRequired(String value, String message) {

        if (value == null || value.isBlank()) {
            throw new ValidationException(message);
        }
    }

    private String normalize(String value) {

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }

    private void validateUniqueEmail(
            String email,
            Integer currentConsumerId
    ) {

        Consumer existing = consumerRepository.findByEmail(email);

        if (existing != null
                && !existing.getId().equals(currentConsumerId)) {

            throw new DuplicateResourceException(
                    "Email is already registered."
            );
        }
    }

    private void validateUniquePhone(
            String phone,
            Integer currentConsumerId
    ) {

        if (phone == null) {
            return;
        }

        Consumer existing = consumerRepository.findByPhone(phone);

        if (existing != null
                && !existing.getId().equals(currentConsumerId)) {

            throw new DuplicateResourceException(
                    "Phone number is already registered."
            );
        }
    }

    @Override
    public net.senior.common.bean.ConsumerBean authenticateConsumer(String login, String password) {
        return net.senior.dal.util.HibernateConnectionManager.executeInTransaction(session -> {
            if (login == null || password == null) return null;
            var user = login.contains("@") ? consumerRepository.findByEmail(login.trim()) : consumerRepository.findByPhone(login.trim());
            if (user == null || !net.senior.bll.security.PasswordHasher.verify(password, user.getPassword())) return null;
            return consumerTransformer.transformFromEntityToBean(user, null);
        });
    }
}
