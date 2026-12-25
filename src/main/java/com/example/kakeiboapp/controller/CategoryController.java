package com.example.kakeiboapp.controller;



import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.kakeiboapp.entity.Category;
import com.example.kakeiboapp.form.CategoryForm;
import com.example.kakeiboapp.helper.CategoryHelper;
import com.example.kakeiboapp.service.CategoryService;

import lombok.RequiredArgsConstructor;

/**
 * カテゴリーコントローラー
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryController {
	
	/** DI */
	private final CategoryService categoryService;

	/**
	 * カテゴリーの一覧を表示する
	 * @param model	画面に渡すデータを入れる箱
	 * @return	一覧画面のビュー名
	 */
	@GetMapping
	public String list(Model model) {
		model.addAttribute("categories", categoryService.findAllCategory());
		return "category/list";
	}
	
	/**
	 * 新規作成画面を表示する
	 * @param form	画面に表示するデータを入れる箱
	 * @return	新規作成画面のビュー名
	 */
	@GetMapping("/form")
	public String form(@ModelAttribute CategoryForm form) {
		form.setIsNew(true);
		return "category/form";
	}
	
	/**
	 * カテゴリーの新規登録
	 * @param form	画面から受け取るデータを入れる箱
	 * @param bindingResult	チェックの結果を入れる箱
	 * @param attributes	リダイレクト先に1回だけ渡すデータを入れる箱
	 * @return	一覧画面へリダイレクト（エラーがあれば新規登録画面のビュー名）
	 */
	@PostMapping("/save")
	public String insert(@Validated CategoryForm form, BindingResult bindingResult, 
			RedirectAttributes attributes) {
		if (bindingResult.hasErrors()) {
			form.setIsNew(true);
			return "category/form";
		}
		categoryService.insertCategory(CategoryHelper.convertCategory(form));
		attributes.addFlashAttribute("message", "新しいカテゴリーを登録しました");
		return "redirect:/categories";
	}
	
	/**
	 * 指定されたIDのカテゴリーの編集画面を表示する
	 * @param id	URLから受け取ったID
	 * @param model	画面へ渡すデータを入れる箱
	 * @param attributes	リダイレクト先に渡すデータを入れる箱
	 * @return	編集画面のビュー名（対象のカテゴリーがない場合は一覧へリダイレクト）
	 */
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Category category = categoryService.findByIdCategory(id);
		if (category == null) {
			attributes.addFlashAttribute("errorMessage", "対象のカテゴリーはありません");
			return "redirect:/categories";
		}
		model.addAttribute("categoryForm", CategoryHelper.convertCategoryForm(category));
		return "category/form";
	}
	
	/**
	 * カテゴリーの更新
	 * @param form	画面から受け取ったデータを入れる箱
	 * @param bindingResult	チェックの結果を入れる箱
	 * @param model	画面へ渡すデータを入れる箱
	 * @param attributes	リダイレクト先へ1回だけ渡すデータを入れる箱
	 * @return	一覧へリダイレクト（エラーがあれば編集画面のビュー名）
	 */
	@PostMapping("/update")
	public  String update(@Validated CategoryForm form, BindingResult bindingResult, Model model,
			RedirectAttributes attributes) {
		if (bindingResult.hasErrors()) {
			form.setIsNew(false);
			return "category/form";
		}
		categoryService.updateCategory(CategoryHelper.convertCategory(form));
		attributes.addFlashAttribute("message", "カテゴリーを更新しました");
		return "redirect:/categories";
	}
	
	/**
	 * 指定されたIDのカテゴリーの削除
	 * @param id	URLから受け取ったID
	 * @param attributes	リダイレクト先へ1回だけ渡すデータを入れる箱
	 * @return	一覧へリダイレクト
	 */
	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Integer id, RedirectAttributes attributes) {
		try {
		categoryService.deleteCategory(id);
		attributes.addFlashAttribute("message", "カテゴリーを削除しました");
		} catch (DataIntegrityViolationException e) {
			// 外部キーのエラー（記録で使われているカテゴリー）の時は、削除せずにメッセージを出す
			attributes.addFlashAttribute("errorMessage", "このカテゴリーは記録で使われているため、削除できません");
		}
		return "redirect:/categories";
	}
}
