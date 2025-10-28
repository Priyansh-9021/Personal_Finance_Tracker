package org.example.finance_tracker.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.finance_tracker.auth.AuthService;
import org.example.finance_tracker.dtos.CategoryDto;
import org.example.finance_tracker.dtos.CategoryRequest;
import org.example.finance_tracker.mappers.CategoryMapper;
import org.example.finance_tracker.repositories.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final AuthService authService;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> listCategory(
    ){
       var currUser = authService.getCurrentUser();
       return ResponseEntity.ok().body(
        categoryRepository.findByUserId(currUser.getId())
                .stream()
                .map(categoryMapper::toDto)
                .toList()
       );
    }

    @PostMapping
    public ResponseEntity<CategoryDto> saveCategory(
            @Valid @RequestBody CategoryRequest request, UriComponentsBuilder builer) {
        var currUser=authService.getCurrentUser();
        var category=categoryMapper.toEntity(request);
        category.setUser(currUser);
        categoryRepository.save(category);
        var categoryDto=categoryMapper.toDto(category);
        var uri=builer.path("/category/{id}").buildAndExpand(category.getId()).toUri();
        return ResponseEntity.created(uri).body(categoryDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Long id,
            @Valid  @RequestBody CategoryRequest request
    )
    {
        var category=categoryRepository.findById(id).orElse(null);
        if(category==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    Map.of("error", "Please enter a valid categoryId")
            );
        }
        var currUser=authService.getCurrentUser();
        if(currUser.getId()!=category.getUser().getId()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    Map.of("error","You are not authorised to make update this category")
            );
        }
        category.setName(request.getName());
        category.setType(request.getType());
        categoryRepository.save(category);

        return ResponseEntity.ok().body(categoryMapper.toDto(category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(
            @PathVariable Long id
    )
    {
        var currUser=authService.getCurrentUser();
        var category=categoryRepository.findById(id).orElse(null);
        if (category==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    Map.of("error", "Please enter a valid categoryId")
            );
        }
        if(category.getUser().getId()!=currUser.getId())
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    Map.of("error","You are not authorised to delete this category")
            );
        }
        categoryRepository.delete(category);
        return ResponseEntity.noContent().build();
    }
}
