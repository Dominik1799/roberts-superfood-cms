package com.rs.cmsbe.controller;


import com.rs.cmsbe.dto.request.CustomerOrderCreateRequest;
import com.rs.cmsbe.dto.request.MenuItemCreateRequest;
import com.rs.cmsbe.dto.response.CustomerOrderResponse;
import com.rs.cmsbe.dto.response.ListCustomerOrdersResponse;
import com.rs.cmsbe.dto.response.ListMenuItemsResponse;
import com.rs.cmsbe.dto.response.MenuItemResponse;
import com.rs.cmsbe.enums.CustomerOrderSortingField;
import com.rs.cmsbe.enums.MenuItemSortingField;
import com.rs.cmsbe.service.PublicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class PublicController {

    private final PublicService publicService;

    @GetMapping("/list-menu-items")
    public ListMenuItemsResponse getMenuItems(@RequestParam(required = false) String name,
                                              @RequestParam(required = false) String description,
                                              @RequestParam(required = false) Integer priceEurCentsFrom,
                                              @RequestParam(required = false) Integer priceEurCentsTo,
                                              @RequestParam(required = false, defaultValue = "0") Integer pageNumber,
                                              @RequestParam(required = false, defaultValue = "10") Integer pageSize,
                                              @RequestParam(required = false) MenuItemSortingField sortBy,
                                              @RequestParam(required = false, defaultValue = "true") Boolean ascending,
                                              @RequestParam(required = false, defaultValue = "true") Boolean activeOnly) {
        return publicService.getAllMenuItems(name,
                description,
                priceEurCentsFrom,
                priceEurCentsTo,
                pageNumber,
                pageSize,
                sortBy,
                ascending,
                activeOnly);
    }

    @GetMapping("/list-customer-orders")
    public ListCustomerOrdersResponse getCustomerOrders(@RequestParam(required = false) String customerName,
                                                        @RequestParam(required = false) String customerEmail,
                                                        @RequestParam(required = false) String customerPhoneNumber,
                                                        @RequestParam(required = false) OffsetDateTime createdAtFrom,
                                                        @RequestParam(required = false) OffsetDateTime createdAtTo,
                                                        @RequestParam(required = false) String deliveryAddress,
                                                        @RequestParam(required = false) String specialInstructions,
                                                        @RequestParam(required = false) Integer totalPriceEurCentsFrom,
                                                        @RequestParam(required = false) Integer totalPriceEurCentsTo,
                                                        @RequestParam(required = false, defaultValue = "false") Boolean finished,
                                                        @RequestParam(required = false, defaultValue = "0") Integer pageNumber,
                                                        @RequestParam(required = false, defaultValue = "10") Integer pageSize,
                                                        @RequestParam(required = false) CustomerOrderSortingField sortBy,
                                                        @RequestParam(required = false, defaultValue = "true") Boolean ascending) {
        return publicService.listCustomerOrders(customerName, customerEmail, customerPhoneNumber,
                createdAtFrom, createdAtTo, deliveryAddress, specialInstructions,
                totalPriceEurCentsFrom, totalPriceEurCentsTo, finished, pageNumber, pageSize, sortBy, ascending);
    }

    @GetMapping("/menu-item/{id}")
    public MenuItemResponse getMenuItemById(@PathVariable String id) {
        return publicService.getMenuItemById(id);
    }

    @GetMapping("/customer-order/{id}")
    public CustomerOrderResponse getCustomerOrderById(@PathVariable String id) {
        return publicService.getCustomerOrderById(id);
    }

    @PostMapping("/menu-item")
    public void createMenuItem(@RequestBody MenuItemCreateRequest menuItemCreateRequest) {
        publicService.createMenuItem(menuItemCreateRequest);
    }

    @DeleteMapping("/menu-item/{id}")
    public void deleteMenuItem(@PathVariable String id) {
        publicService.deleteMenuItem(id);
    }


    @PostMapping("/customer-order")
    public void createCustomerOrder(@RequestBody CustomerOrderCreateRequest customerOrderCreateRequest) {
        publicService.createCustomerOrder(customerOrderCreateRequest);
    }

    @PatchMapping("/customer-order/{id}/finish")
    public void finishCustomerOrder(@PathVariable String id) {
        publicService.finishCustomerOrder(id);
    }
}
