package com.example.kakeiboapp.service;

import java.util.List;

import com.example.kakeiboapp.entity.Category;

/**
 * カテゴリーサービス
 */
public interface CategoryService {
	/** カテゴリーを全件取得する */
	public List<Category> findAllCategory();
	
	/** 指定されたIDのカテゴリーを1件取得する */
	public Category findByIdCategory(Integer id);
	
	/** カテゴリーを登録する */
	public void insertCategory(Category category);
	
	/** カテゴリーを更新する */
	public void updateCategory(Category category);
	
	/** 指定されたIDのカテゴリーを削除する */
	public void deleteCategory(Integer id);
}
