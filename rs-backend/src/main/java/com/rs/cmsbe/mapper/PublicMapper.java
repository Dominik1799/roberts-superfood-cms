package com.rs.cmsbe.mapper;

import com.rs.cmsbe.dto.response.MenuItemResponse;
import com.rs.cmsbe.persistence.entity.MenuItem;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface PublicMapper {
    MenuItemResponse menuItemToMenuItemResponse(MenuItem menuItem);
}
