package net.senior.bll;

import java.sql.Timestamp;
import java.util.List;
import net.senior.bll.manager.address.AddressManager;
import net.senior.bll.manager.address.AddressManagerImpl;
import net.senior.bll.manager.adminUser.AdminManager;
import net.senior.bll.manager.adminUser.AdminManagerImpl;
import net.senior.bll.manager.branch.BranchManager;
import net.senior.bll.manager.branch.BranchManagerImpl;
import net.senior.bll.manager.category.CategoryManager;
import net.senior.bll.manager.category.CategoryManagerImpl;
import net.senior.bll.manager.consumer.ConsumerManager;
import net.senior.bll.manager.consumer.ConsumerManagerImpl;
import net.senior.bll.manager.delivery.DeliveryManager;
import net.senior.bll.manager.delivery.DeliveryManagerImpl;
import net.senior.bll.manager.lookup.LookupsManager;
import net.senior.bll.manager.lookup.LookupsManagerImpl;
import net.senior.bll.manager.menu.MenuManager;
import net.senior.bll.manager.menu.MenuManagerImpl;
import net.senior.bll.manager.order.OrderManager;
import net.senior.bll.manager.order.OrderManagerImpl;
import net.senior.bll.manager.provider.ProviderManager;
import net.senior.bll.manager.provider.ProviderManagerImpl;
import net.senior.bll.manager.providerUser.ProviderUserManager;
import net.senior.bll.manager.providerUser.ProviderUserManagerImpl;
import net.senior.common.bean.AddressBean;
import net.senior.common.bean.AdminUserBean;
import net.senior.common.bean.AreaBean;
import net.senior.common.bean.BranchBean;
import net.senior.common.bean.CategoryBean;
import net.senior.common.bean.CityBean;
import net.senior.common.bean.ConsumerBean;
import net.senior.common.bean.DeliveryAreaBean;
import net.senior.common.bean.OrderBean;
import net.senior.common.bean.ProductBean;
import net.senior.common.bean.ProviderBean;
import net.senior.common.bean.ProviderUserBean;
import net.senior.dal.repository.AdminUserRepository;
import net.senior.dal.repository.AreaRepository;
import net.senior.dal.repository.BranchRepository;
import net.senior.dal.repository.CategoryRepository;
import net.senior.dal.repository.CityRepository;
import net.senior.dal.repository.ConsumerAddressRepository;
import net.senior.dal.repository.ConsumerRepository;
import net.senior.dal.repository.DeliveryAreaRepository;
import net.senior.dal.repository.OrderItemRepository;
import net.senior.dal.repository.OrderRepository;
import net.senior.dal.repository.ProductRepository;
import net.senior.dal.repository.ProviderRepository;
import net.senior.dal.repository.ProviderUserRepository;


public class SeniorBLGateway {

    private final LookupsManager lookupsManager;
    private final ProviderManager providerManager;
    private final BranchManager branchManager;
    private final DeliveryManager deliveryManager;
    private final CategoryManager categoryManager;
    private final MenuManager menuManager;
    private final ConsumerManager consumerManager;
    private final AddressManager addressManager;
    private final OrderManager orderManager;
    private final ProviderUserManager providerUserManager;
    private final AdminManager adminManager;

    public SeniorBLGateway() {
        this(
                new LookupsManagerImpl(),
                new ProviderManagerImpl(
                        new ProviderRepository()),
                new BranchManagerImpl(
                        new BranchRepository(),
                        new AreaRepository(),
                        new ProviderRepository()),
                new DeliveryManagerImpl(
                        new DeliveryAreaRepository(),
                        new BranchRepository(),
                        new AreaRepository()),
                new CategoryManagerImpl(
                        new CategoryRepository(),
                        new ProviderRepository()),
                new MenuManagerImpl(),
                new ConsumerManagerImpl(
                        new ConsumerRepository()),
                new AddressManagerImpl(
                        new ConsumerAddressRepository(),
                        new ConsumerRepository(),
                        new CityRepository()),
                new OrderManagerImpl(
                        new OrderRepository(),
                        new OrderItemRepository(),
                        new ConsumerRepository(),
                        new BranchRepository(),
                        new AreaRepository(),
                        new ConsumerAddressRepository(),
                        new DeliveryAreaRepository(),
                        new ProductRepository()),
                new ProviderUserManagerImpl(
                        new ProviderUserRepository(),
                        new ProviderRepository(),
                        new BranchRepository()),
                new AdminManagerImpl(
                        new AdminUserRepository())
        );
    }

    /** للاختبارات: يسمح بتمرير Managers بديلة (mocks). */
    public SeniorBLGateway(
            LookupsManager lookupsManager,
            ProviderManager providerManager,
            BranchManager branchManager,
            DeliveryManager deliveryManager,
            CategoryManager categoryManager,
            MenuManager menuManager,
            ConsumerManager consumerManager,
            AddressManager addressManager,
            OrderManager orderManager,
            ProviderUserManager providerUserManager,
            AdminManager adminManager
    ) {
        this.lookupsManager = lookupsManager;
        this.providerManager = providerManager;
        this.branchManager = branchManager;
        this.deliveryManager = deliveryManager;
        this.categoryManager = categoryManager;
        this.menuManager = menuManager;
        this.consumerManager = consumerManager;
        this.addressManager = addressManager;
        this.orderManager = orderManager;
        this.providerUserManager = providerUserManager;
        this.adminManager = adminManager;
    }

    // =========================================================
    // المدن والمناطق (City / Area)
    // =========================================================

    public CityBean addCity(CityBean cityBean) {
        return lookupsManager.addCity(cityBean);
    }

    public CityBean addCity(CityBean cityBean, String lang) {
        return lookupsManager.addCity(cityBean, lang);
    }

    public CityBean updateCity(CityBean cityBean, String lang) {
        return lookupsManager.updateCity(cityBean, lang);
    }

    public void deleteCity(Integer cityId) {
        lookupsManager.deleteCity(cityId);
    }

    public CityBean findCityById(Integer cityId, String lang) {
        return lookupsManager.findCityById(cityId, lang);
    }

    public List<CityBean> findAllCities() {
        return lookupsManager.findAllCities();
    }

    public List<CityBean> findAllCities(String lang) {
        return lookupsManager.findAllCities(lang);
    }

    public List<CityBean> searchCities(String keyword, String lang) {
        return lookupsManager.searchCities(keyword, lang);
    }

    public Long countCities() {
        return lookupsManager.countCities();
    }

    public AreaBean addArea(AreaBean areaBean, String lang) {
        return lookupsManager.addArea(areaBean, lang);
    }

    public AreaBean updateArea(AreaBean areaBean, String lang) {
        return lookupsManager.updateArea(areaBean, lang);
    }

    public void deleteArea(Integer areaId) {
        lookupsManager.deleteArea(areaId);
    }

    public AreaBean findAreaById(Integer areaId, String lang) {
        return lookupsManager.findAreaById(areaId, lang);
    }

    public List<AreaBean> findAllAreas(String lang) {
        return lookupsManager.findAllAreas(lang);
    }

    public List<AreaBean> findAreasByCity(Integer cityId, String lang) {
        return lookupsManager.findAreasByCity(cityId, lang);
    }

    public List<AreaBean> searchAreas(String keyword, String lang) {
        return lookupsManager.searchAreas(keyword, lang);
    }

    public Long countAreas() {
        return lookupsManager.countAreas();
    }

    public Long countAreasByCity(Integer cityId) {
        return lookupsManager.countAreasByCity(cityId);
    }

    // =========================================================
    // مقدمو الخدمة (Provider)
    // =========================================================

    public ProviderBean addProvider(ProviderBean providerBean, String lang) {
        return providerManager.addProvider(providerBean, lang);
    }

    public ProviderBean updateProvider(ProviderBean providerBean, String lang) {
        return providerManager.updateProvider(providerBean, lang);
    }

    public void deleteProvider(Integer providerId) {
        providerManager.deleteProvider(providerId);
    }

    public ProviderBean findProviderById(Integer providerId, String lang) {
        return providerManager.findProviderById(providerId, lang);
    }

    public ProviderBean findProviderByHotline(String hotline, String lang) {
        return providerManager.findProviderByHotline(hotline, lang);
    }

    public List<ProviderBean> findAllProviders(String lang) {
        return providerManager.findAllProviders(lang);
    }

    public List<ProviderBean> findProvidersWithBranches(String lang) {
        return providerManager.findProvidersWithBranches(lang);
    }

    public List<ProviderBean> findProvidersWithoutBranches(String lang) {
        return providerManager.findProvidersWithoutBranches(lang);
    }

    public List<ProviderBean> findProvidersWithCategories(String lang) {
        return providerManager.findProvidersWithCategories(lang);
    }

    public List<ProviderBean> findProvidersWithoutCategories(String lang) {
        return providerManager.findProvidersWithoutCategories(lang);
    }

    public List<ProviderBean> findProvidersWithUsers(String lang) {
        return providerManager.findProvidersWithUsers(lang);
    }

    public List<ProviderBean> findProvidersWithoutUsers(String lang) {
        return providerManager.findProvidersWithoutUsers(lang);
    }

    public List<ProviderBean> searchProviders(String keyword, String lang) {
        return providerManager.searchProviders(keyword, lang);
    }

    public Long countProviders() {
        return providerManager.countProviders();
    }

    public Long countProvidersWithBranches() {
        return providerManager.countProvidersWithBranches();
    }

    public Long countProvidersWithCategories() {
        return providerManager.countProvidersWithCategories();
    }

    public Long countProvidersWithUsers() {
        return providerManager.countProvidersWithUsers();
    }

    // =========================================================
    // الفروع (Branch)
    // =========================================================

    public BranchBean addBranch(BranchBean branchBean, Integer providerId, String lang) {
        return branchManager.addBranch(branchBean, providerId, lang);
    }

    public BranchBean updateBranch(BranchBean branchBean, Integer providerId, String lang) {
        return branchManager.updateBranch(branchBean, providerId, lang);
    }

    public void deleteBranch(Integer branchId, Integer providerId) {
        branchManager.deleteBranch(branchId, providerId);
    }

    public BranchBean findBranchById(Integer branchId, Integer providerId, String lang) {
        return branchManager.findBranchById(branchId, providerId, lang);
    }

    public List<BranchBean> findAllBranches(Integer providerId, String lang) {
        return branchManager.findAllBranches(providerId, lang);
    }

    public List<BranchBean> findBranchesByArea(Integer areaId, Integer providerId, String lang) {
        return branchManager.findBranchesByArea(areaId, providerId, lang);
    }

    public List<BranchBean> searchBranches(String keyword, Integer providerId, String lang) {
        return branchManager.searchBranches(keyword, providerId, lang);
    }

    public Long countBranches(Integer providerId) {
        return branchManager.countBranches(providerId);
    }

    // =========================================================
    // مناطق التوصيل (Delivery Area)
    // =========================================================

    public DeliveryAreaBean addDeliveryArea(
            DeliveryAreaBean bean,
            Integer providerId,
            String lang
    ) {
        return deliveryManager.addDeliveryArea(bean, providerId, lang);
    }

    public DeliveryAreaBean updateDeliveryArea(
            DeliveryAreaBean bean,
            Integer providerId,
            String lang
    ) {
        return deliveryManager.updateDeliveryArea(bean, providerId, lang);
    }

    public void deleteDeliveryArea(Integer deliveryAreaId, Integer providerId) {
        deliveryManager.deleteDeliveryArea(deliveryAreaId, providerId);
    }

    public DeliveryAreaBean findDeliveryAreaById(
            Integer deliveryAreaId,
            Integer providerId,
            String lang
    ) {
        return deliveryManager.findDeliveryAreaById(deliveryAreaId, providerId, lang);
    }

    public List<DeliveryAreaBean> findDeliveryAreasByBranch(
            Integer branchId,
            Integer providerId,
            String lang
    ) {
        return deliveryManager.findDeliveryAreasByBranch(branchId, providerId, lang);
    }

    public List<DeliveryAreaBean> findDeliveryAreasByArea(
            Integer areaId,
            Integer providerId,
            String lang
    ) {
        return deliveryManager.findDeliveryAreasByArea(areaId, providerId, lang);
    }

    public List<DeliveryAreaBean> findAllDeliveryAreas(Integer providerId, String lang) {
        return deliveryManager.findAllDeliveryAreas(providerId, lang);
    }

    public Long countDeliveryAreas(Integer providerId) {
        return deliveryManager.countDeliveryAreas(providerId);
    }

    public Long countDeliveryAreasByBranch(Integer branchId, Integer providerId) {
        return deliveryManager.countDeliveryAreasByBranch(branchId, providerId);
    }

    // =========================================================
    // التصنيفات (Category)
    // =========================================================

    public CategoryBean addCategory(CategoryBean categoryBean, Integer providerId, String lang) {
        return categoryManager.addCategory(categoryBean, providerId, lang);
    }

    public CategoryBean updateCategory(CategoryBean categoryBean, Integer providerId, String lang) {
        return categoryManager.updateCategory(categoryBean, providerId, lang);
    }

    public void deleteCategory(Integer categoryId, Integer providerId) {
        categoryManager.deleteCategory(categoryId, providerId);
    }

    public CategoryBean findCategoryById(Integer categoryId, Integer providerId, String lang) {
        return categoryManager.findCategoryById(categoryId, providerId, lang);
    }

    public List<CategoryBean> findAllCategories(Integer providerId, String lang) {
        return categoryManager.findAllCategories(providerId, lang);
    }

    public List<CategoryBean> searchCategories(String keyword, Integer providerId, String lang) {
        return categoryManager.searchCategories(keyword, providerId, lang);
    }

    public Long countCategories(Integer providerId) {
        return categoryManager.countCategories(providerId);
    }

    // =========================================================
    // المنيو والمنتجات (Product)
    // =========================================================

    public ProductBean addProduct(ProductBean productBean, Integer providerId, String lang) {
        return menuManager.addProduct(productBean, providerId, lang);
    }

    public ProductBean updateProduct(ProductBean productBean, Integer providerId, String lang) {
        return menuManager.updateProduct(productBean, providerId, lang);
    }

    public ProductBean activateProduct(Integer productId, Integer providerId, String lang) {
        return menuManager.activateProduct(productId, providerId, lang);
    }

    public ProductBean deactivateProduct(Integer productId, Integer providerId, String lang) {
        return menuManager.deactivateProduct(productId, providerId, lang);
    }

    public ProductBean findProductById(Integer productId, Integer providerId, String lang) {
        return menuManager.findProductById(productId, providerId, lang);
    }

    public List<ProductBean> findAllProducts(Integer providerId, String lang) {
        return menuManager.findAllProducts(providerId, lang);
    }

    public List<ProductBean> findAllActiveProducts(Integer providerId, String lang) {
        return menuManager.findAllActiveProducts(providerId, lang);
    }

    public List<ProductBean> findProductsByCategory(
            Integer categoryId,
            Integer providerId,
            String lang
    ) {
        return menuManager.findProductsByCategory(categoryId, providerId, lang);
    }

    public List<ProductBean> findProductsByCategoryAndStatus(
            Integer categoryId,
            Boolean active,
            Integer providerId,
            String lang
    ) {
        return menuManager.findProductsByCategoryAndStatus(categoryId, active, providerId, lang);
    }

    public List<ProductBean> findProductsByName(String keyword, Integer providerId, String lang) {
        return menuManager.findProductsByName(keyword, providerId, lang);
    }

    public List<ProductBean> findProductsByDescription(
            String keyword,
            Integer providerId,
            String lang
    ) {
        return menuManager.findProductsByDescription(keyword, providerId, lang);
    }

    public List<ProductBean> findProductsByPriceRange(
            Float minPrice,
            Float maxPrice,
            Integer providerId,
            String lang
    ) {
        return menuManager.findProductsByPriceRange(minPrice, maxPrice, providerId, lang);
    }

    public Long countProducts(Integer providerId) {
        return menuManager.countProducts(providerId);
    }

    public Long countProductsByCategory(Integer categoryId, Integer providerId) {
        return menuManager.countProductsByCategory(categoryId, providerId);
    }

    public Long countProductsByStatus(Boolean active, Integer providerId) {
        return menuManager.countProductsByStatus(active, providerId);
    }

    // =========================================================
    // العملاء (Consumer)
    // =========================================================

    public ConsumerBean registerConsumer(ConsumerBean bean) {
        return consumerManager.registerConsumer(bean);
    }

    public ConsumerBean updateConsumerProfile(ConsumerBean bean) {
        return consumerManager.updateConsumerProfile(bean);
    }

    public ConsumerBean findConsumerById(Integer consumerId) {
        return consumerManager.findConsumerById(consumerId);
    }

    public ConsumerBean findConsumerByEmail(String email) {
        return consumerManager.findConsumerByEmail(email);
    }

    public ConsumerBean findConsumerByPhone(String phone) {
        return consumerManager.findConsumerByPhone(phone);
    }

    public List<ConsumerBean> findAllConsumers() {
        return consumerManager.findAllConsumers();
    }

    public List<ConsumerBean> findAllConsumersOrderByFullname() {
        return consumerManager.findAllConsumersOrderByFullname();
    }

    public List<ConsumerBean> findConsumersByGender(String gender) {
        return consumerManager.findConsumersByGender(gender);
    }

    public List<ConsumerBean> searchConsumersByFullname(String keyword) {
        return consumerManager.searchConsumersByFullname(keyword);
    }

    public Long countConsumers() {
        return consumerManager.countConsumers();
    }

    // =========================================================
    // عناوين العملاء (Address)
    // =========================================================

    public AddressBean addAddress(AddressBean bean, Integer consumerId, String lang) {
        return addressManager.addAddress(bean, consumerId, lang);
    }

    public AddressBean updateAddress(AddressBean bean, Integer consumerId, String lang) {
        return addressManager.updateAddress(bean, consumerId, lang);
    }

    public void deleteAddress(Integer addressId, Integer consumerId) {
        addressManager.deleteAddress(addressId, consumerId);
    }

    public AddressBean findAddressById(Integer addressId, Integer consumerId, String lang) {
        return addressManager.findAddressById(addressId, consumerId, lang);
    }

    public AddressBean findAddressByLabel(String label, Integer consumerId, String lang) {
        return addressManager.findAddressByLabel(label, consumerId, lang);
    }

    public List<AddressBean> findAllAddresses(Integer consumerId, String lang) {
        return addressManager.findAllAddresses(consumerId, lang);
    }

    public List<AddressBean> findActiveAddresses(Integer consumerId, String lang) {
        return addressManager.findActiveAddresses(consumerId, lang);
    }

    public List<AddressBean> findInactiveAddresses(Integer consumerId, String lang) {
        return addressManager.findInactiveAddresses(consumerId, lang);
    }

    public List<AddressBean> findAddressesByCity(Integer cityId, Integer consumerId, String lang) {
        return addressManager.findAddressesByCity(cityId, consumerId, lang);
    }

    public List<AddressBean> searchAddressesByStreet(
            String street,
            Integer consumerId,
            String lang
    ) {
        return addressManager.searchAddressesByStreet(street, consumerId, lang);
    }

    public List<AddressBean> searchAddressesByLandmark(
            String landmark,
            Integer consumerId,
            String lang
    ) {
        return addressManager.searchAddressesByLandmark(landmark, consumerId, lang);
    }

    public AddressBean updateAddressStatus(
            Integer addressId,
            Integer consumerId,
            Boolean active,
            String lang
    ) {
        return addressManager.updateAddressStatus(addressId, consumerId, active, lang);
    }

    public Long countAddresses(Integer consumerId) {
        return addressManager.countAddresses(consumerId);
    }

    // =========================================================
    // الطلبات (Order)
    // =========================================================

    public OrderBean createOrder(OrderBean orderBean, Integer consumerId, String lang) {
        return orderManager.createOrder(orderBean, consumerId, lang);
    }

    public OrderBean cancelOrderByConsumer(Integer orderId, Integer consumerId, String lang) {
        return orderManager.cancelOrderByConsumer(orderId, consumerId, lang);
    }

    public OrderBean updateOrderStatusByProvider(
            Integer orderId,
            Integer providerId,
            String newStatus,
            String lang
    ) {
        return orderManager.updateOrderStatusByProvider(orderId, providerId, newStatus, lang);
    }

    public OrderBean findOrderByIdForConsumer(Integer orderId, Integer consumerId, String lang) {
        return orderManager.findOrderByIdForConsumer(orderId, consumerId, lang);
    }

    public OrderBean findOrderByIdForProvider(Integer orderId, Integer providerId, String lang) {
        return orderManager.findOrderByIdForProvider(orderId, providerId, lang);
    }

    public List<OrderBean> findOrdersByConsumer(Integer consumerId, String lang) {
        return orderManager.findOrdersByConsumer(consumerId, lang);
    }

    public List<OrderBean> findOrdersByBranch(Integer branchId, Integer providerId, String lang) {
        return orderManager.findOrdersByBranch(branchId, providerId, lang);
    }

    public List<OrderBean> findOrdersByStatusForBranch(
            Integer branchId,
            Integer providerId,
            String status,
            String lang
    ) {
        return orderManager.findOrdersByStatusForBranch(branchId, providerId, status, lang);
    }

    public List<OrderBean> findOrdersByDateRange(Timestamp from, Timestamp to, String lang) {
        return orderManager.findOrdersByDateRange(from, to, lang);
    }

    public List<OrderBean> findOrdersWithItems(String lang) {
        return orderManager.findOrdersWithItems(lang);
    }

    public List<OrderBean> findOrdersWithoutItems(String lang) {
        return orderManager.findOrdersWithoutItems(lang);
    }

    public List<OrderBean> findAllOrders(String lang) {
        return orderManager.findAllOrders(lang);
    }

    public Long countOrders() {
        return orderManager.countOrders();
    }

    public Long countOrdersByConsumer(Integer consumerId) {
        return orderManager.countOrdersByConsumer(consumerId);
    }

    public Long countOrdersByBranch(Integer branchId, Integer providerId) {
        return orderManager.countOrdersByBranch(branchId, providerId);
    }

    public Long countOrdersByStatus(String status) {
        return orderManager.countOrdersByStatus(status);
    }

    // =========================================================
    // مستخدمو مقدم الخدمة (Provider User)
    // =========================================================

    public ProviderUserBean addProviderUser(
            ProviderUserBean bean,
            Integer providerId,
            String lang
    ) {
        return providerUserManager.addProviderUser(bean, providerId, lang);
    }

    public ProviderUserBean updateProviderUser(
            ProviderUserBean bean,
            Integer providerId,
            String lang
    ) {
        return providerUserManager.updateProviderUser(bean, providerId, lang);
    }

    public void deleteProviderUser(Integer userId, Integer providerId) {
        providerUserManager.deleteProviderUser(userId, providerId);
    }

    public ProviderUserBean findProviderUserById(Integer userId, Integer providerId, String lang) {
        return providerUserManager.findProviderUserById(userId, providerId, lang);
    }

    public List<ProviderUserBean> findAllProviderUsers(Integer providerId, String lang) {
        return providerUserManager.findAllProviderUsers(providerId, lang);
    }

    public List<ProviderUserBean> findProviderUsersByBranch(
            Integer branchId,
            Integer providerId,
            String lang
    ) {
        return providerUserManager.findProviderUsersByBranch(branchId, providerId, lang);
    }

    public List<ProviderUserBean> searchProviderUsers(
            String keyword,
            Integer providerId,
            String lang
    ) {
        return providerUserManager.searchProviderUsers(keyword, providerId, lang);
    }

    public List<ProviderUserBean> findProviderUsersByStatus(
            Boolean active,
            Integer providerId,
            String lang
    ) {
        return providerUserManager.findProviderUsersByStatus(active, providerId, lang);
    }

    public ProviderUserBean updateProviderUserStatus(
            Integer userId,
            Integer providerId,
            Boolean active,
            String lang
    ) {
        return providerUserManager.updateProviderUserStatus(userId, providerId, active, lang);
    }

    public Long countProviderUsers(Integer providerId) {
        return providerUserManager.countProviderUsers(providerId);
    }

    // =========================================================
    // مديرو النظام (Admin)
    // =========================================================

    public AdminUserBean addAdmin(AdminUserBean bean) {
        return adminManager.addAdmin(bean);
    }

    public AdminUserBean updateAdmin(AdminUserBean bean) {
        return adminManager.updateAdmin(bean);
    }

    public void deleteAdmin(Integer adminId) {
        adminManager.deleteAdmin(adminId);
    }

    public AdminUserBean findAdminById(Integer adminId) {
        return adminManager.findAdminById(adminId);
    }

    public List<AdminUserBean> findAllAdmins() {
        return adminManager.findAllAdmins();
    }

    public AdminUserBean findAdminByUsername(String username) {
        return adminManager.findAdminByUsername(username);
    }

    public List<AdminUserBean> searchAdmins(String keyword) {
        return adminManager.searchAdmins(keyword);
    }

    public List<AdminUserBean> findAdminsByStatus(Boolean active) {
        return adminManager.findAdminsByStatus(active);
    }

    public AdminUserBean updateAdminStatus(Integer adminId, Boolean active) {
        return adminManager.updateAdminStatus(adminId, active);
    }

    public AdminUserBean authenticateAdmin(String username, String password) {
        return adminManager.authenticateAdmin(username, password);
    }

    public Long countAdmins() {
        return adminManager.countAdmins();
    }

    public ConsumerBean authenticateConsumer(String login, String password) {
        return consumerManager.authenticateConsumer(login, password);
    }

    public ProviderUserBean authenticateProviderUser(String login, String password) {
        return providerUserManager.authenticateProviderUser(login, password);
    }
}
