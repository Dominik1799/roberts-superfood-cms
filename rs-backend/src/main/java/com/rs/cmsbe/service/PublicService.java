package com.rs.cmsbe.service;

import com.rs.cmsbe.dto.request.CustomerOrderCreateRequest;
import com.rs.cmsbe.dto.request.MenuItemCreateRequest;
import com.rs.cmsbe.dto.response.CustomerOrderResponse;
import com.rs.cmsbe.dto.response.ListCustomerOrdersResponse;
import com.rs.cmsbe.dto.response.ListMenuItemsResponse;
import com.rs.cmsbe.dto.response.MenuItemResponse;
import com.rs.cmsbe.enums.CustomerOrderSortingField;
import com.rs.cmsbe.enums.MenuItemSortingField;
import com.rs.cmsbe.enums.SortingField;
import com.rs.cmsbe.mapper.PublicMapper;
import com.rs.cmsbe.persistence.entity.CustomerOrder;
import com.rs.cmsbe.persistence.entity.MenuItem;
import com.rs.cmsbe.persistence.entity.OrderItem;
import com.rs.cmsbe.persistence.repository.CustomerOrderRepository;
import com.rs.cmsbe.persistence.repository.MenuItemRepository;
import com.rs.cmsbe.persistence.specification.FilterSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class PublicService {

    private final PublicMapper publicMapper;

    private final MenuItemRepository menuItemRepository;

    private final CustomerOrderRepository customerOrderRepository;

    private Pageable getPageableForSorting(Integer pageNumber,
                                           Integer pageSize,
                                           SortingField sortBy,
                                           Boolean ascending) {
        if (sortBy != null) {
            var sortDirection = ascending ? Sort.Direction.ASC : Sort.Direction.DESC;
            return PageRequest.of(pageNumber, pageSize, Sort.by(sortDirection, sortBy.getEntityFieldName()));
        } else {
            return PageRequest.of(pageNumber, pageSize);
        }

    }

    public ListMenuItemsResponse getAllMenuItems(String name,
                                                 String description,
                                                 Integer priceEurCentsFrom,
                                                 Integer priceEurCentsTo,
                                                 Integer pageNumber,
                                                 Integer pageSize,
                                                 MenuItemSortingField sortBy,
                                                 Boolean ascending,
                                                 Boolean activeOnly) {
        Pageable pageable = getPageableForSorting(pageNumber, pageSize, sortBy, ascending);
        var menuItemsPage = menuItemRepository.findAll(
                FilterSpecification.search(name, description, priceEurCentsFrom, priceEurCentsTo, activeOnly),
                pageable);
        var menuItemsResponseItems = menuItemsPage.getContent().stream().map(publicMapper::menuItemToMenuItemResponseItem).toList();
        return new ListMenuItemsResponse(menuItemsResponseItems,
                menuItemsPage.getNumber(),
                menuItemsPage.getSize(),
                menuItemsPage.getTotalElements(),
                menuItemsPage.getTotalPages(),
                menuItemsPage.isFirst(),
                menuItemsPage.isLast());
    }

    public void createMenuItem(MenuItemCreateRequest menuItemCreateRequest) {
        var item = MenuItem.builder()
                .name(menuItemCreateRequest.name())
                .description(menuItemCreateRequest.description())
                .priceEurCents(menuItemCreateRequest.priceEurCents())
                .build();
        menuItemRepository.save(item);
    }

    public void createCustomerOrder(CustomerOrderCreateRequest customerOrderCreateRequest) {
        List<OrderItem> orderItemList = new ArrayList<>();
        Set<UUID> menuItemsIds = new HashSet<>();
        for (var orderItemRequest : customerOrderCreateRequest.orderItems()) {
            if (menuItemsIds.contains(orderItemRequest.menuItemId())) {
                throw new IllegalArgumentException("Duplicate menu item in order: " + orderItemRequest.menuItemId());
            }
            var menuItem = menuItemRepository.findById(orderItemRequest.menuItemId())
                    .orElseThrow(() -> new IllegalArgumentException("Menu item not found with id: " + orderItemRequest.menuItemId()));
            var orderItem = OrderItem.builder()
                    .menuItem(menuItem)
                    .quantity(orderItemRequest.quantity())
                    .priceAtOrderTimeEurCents(menuItem.getPriceEurCents())
                    .build();
            orderItemList.add(orderItem);
            menuItemsIds.add(orderItemRequest.menuItemId());
        }
        var totalPriceEurCents = orderItemList.stream()
                .mapToInt(oi -> oi.getPriceAtOrderTimeEurCents() * oi.getQuantity())
                .sum();
        var customerOrder = CustomerOrder.builder()
                .customerEmail(customerOrderCreateRequest.customerEmail())
                .customerName(customerOrderCreateRequest.customerName())
                .deliveryAddress(customerOrderCreateRequest.deliveryAddress())
                .customerPhoneNumber(customerOrderCreateRequest.customerPhoneNumber())
                .finished(false)
                .createdAt(OffsetDateTime.now())
                .totalPriceEurCents(totalPriceEurCents)
                .specialInstructions(customerOrderCreateRequest.specialInstructions())
                .orderItems(orderItemList)
                .build();

        orderItemList.forEach(oi -> oi.setCustomerOrder(customerOrder));
        customerOrderRepository.save(customerOrder);
    }

    public MenuItemResponse getMenuItemById(String id) {
        var menuItem = menuItemRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found with id: " + id));
        return publicMapper.menuItemToMenuItemResponseItem(menuItem);
    }

    public CustomerOrderResponse getCustomerOrderById(String id) {
        var customerOrder = customerOrderRepository.findById(Long.parseLong(id))
                .orElseThrow(() -> new IllegalArgumentException("Customer order not found with id: " + id));
        return publicMapper.customerOrderToCustomerOrderResponse(customerOrder);
    }

    public ListCustomerOrdersResponse listCustomerOrders(String customerName,
                                                    String customerEmail,
                                                    String customerPhoneNumber,
                                                    OffsetDateTime createdAtFrom,
                                                    OffsetDateTime createdAtTo,
                                                    String deliveryAddress,
                                                    String specialInstructions,
                                                    Integer totalPriceEurCentsFrom,
                                                    Integer totalPriceEurCentsTo,
                                                    Boolean finished,
                                                    Integer pageNumber,
                                                    Integer pageSize,
                                                    CustomerOrderSortingField sortBy,
                                                    Boolean ascending) {
        Pageable pageable = getPageableForSorting(pageNumber, pageSize, sortBy, ascending);
        var customerOrdersPage = customerOrderRepository.findAll(
                FilterSpecification.search(customerName, customerEmail, customerPhoneNumber, createdAtFrom, createdAtTo,
                        deliveryAddress, specialInstructions, totalPriceEurCentsFrom, totalPriceEurCentsTo, finished),
                pageable);
        var customerOrdersResponseItems = customerOrdersPage.getContent().stream()
                .map(publicMapper::customerOrderToCustomerOrderResponse)
                .toList();
        return new ListCustomerOrdersResponse(customerOrdersResponseItems,
                customerOrdersPage.getNumber(),
                customerOrdersPage.getSize(),
                customerOrdersPage.getTotalElements(),
                customerOrdersPage.getTotalPages(),
                customerOrdersPage.isFirst(),
                customerOrdersPage.isLast());
    }

    public void deleteMenuItem(String id) {
        var menuItem = menuItemRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found with id: " + id));
        menuItem.setDeleted(true);
        menuItemRepository.save(menuItem);
    }

    public void finishCustomerOrder(String id) {
        var customerOrder = customerOrderRepository.findById(Long.parseLong(id))
                .orElseThrow(() -> new IllegalArgumentException("Customer order not found with id: " + id));
        customerOrder.setFinished(true);
        customerOrderRepository.save(customerOrder);
    }
}
