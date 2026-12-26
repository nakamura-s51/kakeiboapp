package com.example.kakeiboapp.controller;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.kakeiboapp.service.CategoryService;

/**
 * CategoryController のテスト（Service はニセモノに差し替える）
 */
// CategoryController だけを動かすテスト
@WebMvcTest(CategoryController.class)
public class CategoryControllerTest {
	
	// テスト用の偽ブラウザ
	@Autowired
	private MockMvc mockMvc;
	
	// Springの中にのCategoryServiceをニセモノに差し替える
	@MockitoBean
	private CategoryService categoryService;
	
	@Test
	void 使われているカテゴリーを削除するとエラーメッセージが出る() throws Exception {
		// deleteCategory(1) が呼ばれたら、外部キーのエラーを投げるようにする
		doThrow(new DataIntegrityViolationException("使用中"))  // doThrow(new 〇〇Exception(...))：〇〇のエラーを投げてね
			.when(categoryService).deleteCategory(1); // .when(categoryService)	このニセモノがdeleteCategory(1) を呼ばれたときに
		
		// 実行と確認：削除のURLにPOSTすると、一覧へリダイレクトされ、errorMessageが入っている
		mockMvc.perform(post("/categories/delete/1"))
			.andExpect(status().is3xxRedirection()) // 「300番台（リダイレクト）が返ってきたか」を確かめる
			.andExpect(redirectedUrl("/categories"))
			.andExpect(flash().attributeExists("errorMessage"));
		
	}

	@Test
	void 正常に削除された場合はメッセージが出る() throws Exception {
		// 準備：何も書かない
	    // （doThrow を書かなければ、ニセモノの deleteCategory は何もせず、普通に終わる）
		
		// 実行と確認：削除のURLにPOSTすると、一覧へリダイレクトされ、messageが入っている
		mockMvc.perform(post("/categories/delete/1"))
			.andExpect(status().is3xxRedirection()) 
			.andExpect(redirectedUrl("/categories"))
			.andExpect(flash().attributeExists("message"));
		// 確認：ちゃんと deleteCategory(1) が呼ばれたか
		verify(categoryService).deleteCategory(1);
	}
}
