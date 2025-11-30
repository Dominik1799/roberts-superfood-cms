package com.rs.cmsbe.mapper;

import com.rs.cmsbe.dto.response.CustomerOrderResponse;
import com.rs.cmsbe.dto.response.MenuItemResponse;
import com.rs.cmsbe.persistence.entity.CustomerOrder;
import com.rs.cmsbe.persistence.entity.MenuItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PublicMapper {
    MenuItemResponse menuItemToMenuItemResponseItem(MenuItem menuItem);

    CustomerOrderResponse customerOrderToCustomerOrderResponse(CustomerOrder customerOrder);
}
