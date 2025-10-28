package org.example.finance_tracker.mappers;

import org.example.finance_tracker.dtos.CategoryDto;
import org.example.finance_tracker.dtos.CategoryRequest;
import org.example.finance_tracker.entities.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toDto(Category category);
    Category toEntity(CategoryRequest request);
}
