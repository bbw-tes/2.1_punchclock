package ch.zli.m223.mapper;

import ch.zli.m223.dto.CategoryDTO;
import ch.zli.m223.model.Category;

public class CategoryMapper {
  public static CategoryDTO toDTO(Category entity) {
        CategoryDTO dto = new CategoryDTO();
        dto.id = entity.getId();
        dto.title = entity.getTitle();
        return dto;
    }

    public static Category toEntity(CategoryDTO dto) {
        Category entity = new Category();
        entity.setId(dto.id);
        entity.setTitle(dto.title);
        return entity;
    }
}  

