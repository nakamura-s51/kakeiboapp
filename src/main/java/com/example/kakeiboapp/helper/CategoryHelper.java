package com.example.kakeiboapp.helper;

import com.example.kakeiboapp.entity.Category;
import com.example.kakeiboapp.form.CategoryForm;

/**
 * カテゴリーヘルパー（EntityとFormの詰め替え係）
 */
public class CategoryHelper {

	/**
	 * FormからEntityへ詰め替える
	 * @param form	画面から受け取ったデータを入れる箱
	 * @return	データベースのデータを入れる箱
	 */
	public static Category convertCategory(CategoryForm form) {
		Category category = new Category();
		category.setId(form.getId());
		category.setName(form.getName());
		category.setType(form.getType());
		return  category;
	}
	
	/**
	 * EntityからFormへ詰め替える
	 * @param category	データベースのデータを入れる箱
	 * @return	画面へ表示するデータを入れる箱
	 */
	public static CategoryForm convertCategoryForm(Category category) {
		CategoryForm form = new CategoryForm();
		form.setId(category.getId());
		form.setName(category.getName());
		form.setType(category.getType());
		// 編集画面に表示するためfalseで初期化
		form.setIsNew(false);
		return form;
	}
}

