package com.rs.cmsbe.service;

import com.rs.cmsbe.dto.request.MenuItemCreateRequest;
import com.rs.cmsbe.dto.response.MenuItemResponse;
import com.rs.cmsbe.mapper.PublicMapper;
import com.rs.cmsbe.persistence.entity.MenuItem;
import com.rs.cmsbe.persistence.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PublicService {

    private final PublicMapper publicMapper;

    private final MenuItemRepository menuItemRepository;

    public List<MenuItemResponse> getAllMenuItems() {
        var menuItems = menuItemRepository.findAll();
        List<MenuItemResponse> mappedItems = new ArrayList<>();
        for (var item : menuItems) {
            mappedItems.add(publicMapper.menuItemToMenuItemResponse(item));
        }
        return mappedItems;
    }

    public void createMenuItem(MenuItemCreateRequest menuItemCreateRequest) {
        var item = MenuItem.builder()
                .name(menuItemCreateRequest.name())
                .description(menuItemCreateRequest.description())
                .priceEurCents(menuItemCreateRequest.priceEurCents())
                .build();
        menuItemRepository.save(item);
    }
}
