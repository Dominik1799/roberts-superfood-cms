package com.rs.cmsbe.controller;


import com.rs.cmsbe.dto.request.MenuItemCreateRequest;
import com.rs.cmsbe.dto.response.MenuItemResponse;
import com.rs.cmsbe.service.PublicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class PublicController {

    private final PublicService publicService;

    @GetMapping("/menu-item")
    public List<MenuItemResponse> getMenuItems() {
        return publicService.getAllMenuItems();
    }

    @PostMapping("/menu-item")
    public void createMenuItem(@RequestBody MenuItemCreateRequest menuItemCreateRequest) {
        publicService.createMenuItem(menuItemCreateRequest);
    }
}
