package com.example.kakeiboapp.form;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.kakeiboapp.entity.CategoryForm;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

/**
 * CategoryFormの入力チェックテスト
 */
public class CategoryFormTest {

	private Validator validator;
	
	@BeforeEach
	void setUp() {
		validator = Validation.buildDefaultValidatorFactory().getValidator();
	}
	
	private CategoryForm validCategoryForm() {
		CategoryForm form = new CategoryForm();
		form.setId(1);
		form.setName("カテゴリー名");
		form.setType("INCOME");
		return form;
	}
	
	@Test
	void 正しい入力の場合エラーにならない() {
		CategoryForm form = validCategoryForm();
		Set<ConstraintViolation<CategoryForm>> violations = validator.validate(form);
		assertThat(violations).isEmpty();
	}
	
	@Test
	void 名前がnullの場合エラーになる() {
		CategoryForm form = validCategoryForm();
		form.setName(null);
		Set<ConstraintViolation<CategoryForm>> violations = validator.validate(form);
		assertThat(violations).hasSize(1);
	}
	
	@Test
	void 名前が空文字の場合エラーになる() {
	    CategoryForm form = validCategoryForm();
	    form.setName("");
	    Set<ConstraintViolation<CategoryForm>> violations = validator.validate(form);
	    assertThat(violations).hasSize(1);
	}
	
	@Test
	void 名前が20文字ならエラーにならない() {
		CategoryForm form = validCategoryForm();
		form.setName("あ".repeat(20));
		Set<ConstraintViolation<CategoryForm>> violations = validator.validate(form);
		assertThat(violations).isEmpty();
	}
	
	@Test
	void 名前が21文字ならエラーになる() {
		CategoryForm form = validCategoryForm();
		form.setName("あ".repeat(21));
		Set<ConstraintViolation<CategoryForm>> violations = validator.validate(form);
		assertThat(violations).hasSize(1);
	}
	
	@Test
	void 種類がnullの場合エラーになる() {
		CategoryForm form = validCategoryForm();
		form.setType(null);
		Set<ConstraintViolation<CategoryForm>> violations = validator.validate(form);
		assertThat(violations).hasSize(1);
	}
}
