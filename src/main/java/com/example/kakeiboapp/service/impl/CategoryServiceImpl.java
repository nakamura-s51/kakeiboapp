package com.example.kakeiboapp.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.kakeiboapp.entity.Category;
import com.example.kakeiboapp.repository.CategoryMapper;
import com.example.kakeiboapp.service.CategoryService;

import lombok.RequiredArgsConstructor;
/**
 * カテゴリーサービス実行クラス
 */
@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {
	/** DI */
	private final CategoryMapper categoryMapper;
	
	@Override
	public List<Category> findAllCategory() {
		return categoryMapper.selectAll();
	}

	@Override
	public Category findByIdCategory(Integer id) {
		return categoryMapper.selectById(id);
	}

	@Override
	public void insertCategory(Category category) {
		categoryMapper.insert(category);
	}

	@Override
	public void updateCategory(Category category) {
		categoryMapper.update(category);
	}

	@Override
	public void deleteCategory(Integer id) {
		categoryMapper.delete(id);
	}

}
