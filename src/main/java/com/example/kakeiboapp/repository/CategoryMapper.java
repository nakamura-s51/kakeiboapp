package com.example.kakeiboapp.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.kakeiboapp.entity.Category;

/**
 * カテゴリーMapper
 */
@Mapper
public interface CategoryMapper {

	/** 全件検索 */
	public List<Category> selectAll();
	
	/** 1件検索 */
	public Category selectById(Integer id);
	
	/** 登録 */
	public void insert(Category category);
	
	/** 更新 */
	public void update(Category category);
	
	/** 削除 */
	public void delete(Integer id);
}
