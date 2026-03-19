package br.com.projeto.produto.service;

import br.com.projeto.produto.dto.CategoryDto;
import br.com.projeto.produto.exception.ResourceNotFoundException;
import br.com.projeto.produto.mapper.CustomModelMapper;
import br.com.projeto.produto.model.CategoryModel;
import br.com.projeto.produto.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryDto findById(long id){
        var found = categoryRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Categoria não encontrada!")
        );
        return CustomModelMapper.parseObject(found, CategoryDto.class);
    }

    public List<CategoryDto> findAll(){
        var categories = categoryRepository.findAll();
        return CustomModelMapper.parseObjectList(categories, CategoryDto.class);
    }

    public CategoryDto create(CategoryDto categoryDto){
        CategoryModel categoryModel = CustomModelMapper.parseObject(categoryDto, CategoryModel.class);
        return CustomModelMapper.parseObject(categoryRepository.save(categoryModel), CategoryDto.class);
    }

    public CategoryDto update(CategoryDto categoryDto){
        var found = categoryRepository.findById(categoryDto.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Categoria não encontrada!")
        );
        found.setName(categoryDto.getName());
        return CustomModelMapper.parseObject(categoryRepository.save(found), CategoryDto.class);
    }

    public void delete(long id){
        var found = categoryRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Categoria não encontrada!")
        );
        categoryRepository.delete(found);
    }

}
