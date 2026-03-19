package br.com.projeto.produto.service;

import br.com.projeto.produto.dto.ProductDto;
import br.com.projeto.produto.exception.ResourceNotFoundException;
import br.com.projeto.produto.mapper.CustomModelMapper;
import br.com.projeto.produto.model.ProductModel;
import br.com.projeto.produto.repository.CategoryRepository;
import br.com.projeto.produto.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public ProductDto findById(long id){
        var found = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Produto não encontrado!")
        );
        return CustomModelMapper.parseObject(found, ProductDto.class);
    }

    public List<ProductDto> findAll(){
        var products = productRepository.findAll();
        return CustomModelMapper.parseObjectList(products, ProductDto.class);
    }

    public ProductDto create(ProductDto productDto){
        ProductModel productModel = CustomModelMapper.parseObject(productDto, ProductModel.class);

        long categoryId = productDto.getCategory().getId();
        var category = categoryRepository.findById(categoryId).orElseThrow(
                () -> new ResourceNotFoundException("Categoria não encontrada!")
        );
        productModel.setCategory(category);

        return CustomModelMapper.parseObject(productRepository.save(productModel), ProductDto.class);
    }

    public ProductDto update(ProductDto productDto){
        var found = productRepository.findById(productDto.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Produto não encontrado!")
        );
        found.setName(productDto.getName());

        long categoryId = productDto.getCategory().getId();
        var category = categoryRepository.findById(categoryId).orElseThrow(
                () -> new ResourceNotFoundException("Categoria não encontrada!")
        );
        found.setCategory(category);

        return CustomModelMapper.parseObject(productRepository.save(found), ProductDto.class);
    }

    public void delete(long id){
        var found = productRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Produto não encontrado!")
        );
        productRepository.delete(found);
    }

}
