package com.rs.cmsbe.persistence.repository;

import com.rs.cmsbe.persistence.entity.MenuItem;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface MenuItemRepository extends CrudRepository<MenuItem, UUID> {
}
