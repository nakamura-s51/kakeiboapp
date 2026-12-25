package com.example.kakeiboapp.controller;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.kakeiboapp.entity.Category;
import com.example.kakeiboapp.entity.Record;
import com.example.kakeiboapp.form.RecordForm;
import com.example.kakeiboapp.helper.RecordHelper;
import com.example.kakeiboapp.service.CategoryService;
import com.example.kakeiboapp.service.RecordService;

import lombok.RequiredArgsConstructor;


@Controller
@RequiredArgsConstructor
@RequestMapping("/records")
public class RecordController {

	/** DI */
	private final RecordService recordService;
	private final CategoryService categoryService;
	
	/** 全ての画面で使うカテゴリーの一覧をモデルに入れる */
	@ModelAttribute("categories")
	public List<Category> categories() {
		return categoryService.findAllCategory();
	}
	
	/**
	 * 一覧を表示する
	 * @param model	画面に渡すデータを入れる箱
	 * @return	一覧画面のビュー名
	 */
	@GetMapping
	public String list(
			// ?month=2026-12 を「年月」として受け取る。なければnull
			@RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth month, 
			Model model) {
		// 月の指定がなければ、今月にする
		if (month == null) {
			month = YearMonth.now();
		}
		// その月の最初の日と最後の日を求める
		LocalDate start = month.atDay(1);  //ex:2026-12-01
		LocalDate end = month.atEndOfMonth();  //ex:2026-12-31
		
		// その月の記録と集計・カテゴリーごとの合計リストを画面へ渡す
		model.addAttribute("records", recordService.findByMonth(start, end));
		model.addAttribute("summary", recordService.findSummary(start, end));
		model.addAttribute("expenseByCategory", recordService.findExpenseByCategory(start, end));
		model.addAttribute("month", month);
		
		// 「前の月」「次の月」のボタン用
		model.addAttribute("prevMonth", month.minusMonths(1));
		model.addAttribute("nextMonth", month.plusMonths(1));
		return "record/list";
	}
	
	/**
	 * 新規作成画面を表示する
	 * @param form	画面に渡すデータを入れる箱
	 * @return	新規作成画面のビュー名
	 */
	@GetMapping("/form")
	public String form(@ModelAttribute RecordForm form) {
		// 新規の時に今日の日付を入れておく
		form.setRecordDate(LocalDate.now());
		form.setIsNew(true);
		return "record/form";
	}
	
	/**
	 * 記録を登録する
	 * @param form	画面から受け取ったデータを入れる箱
	 * @param bindingResult	チェックの結果を入れる箱
	 * @param model	画面に渡すデータを入れる箱
	 * @param attributes	リダイレクト先に１回だけ渡すデータを入れる箱
	 * @return	一覧へリダイレクト（エラーがあれば新規作成画面のビュー名）
	 */
	@PostMapping("/save")
	public String insert(@Validated RecordForm form, BindingResult bindingResult, Model model,
			RedirectAttributes attributes) {
		if (bindingResult.hasErrors()) {
			form.setIsNew(true);
			return "record/form";
		}
		recordService.insertRecord(RecordHelper.convertRecord(form));
		attributes.addFlashAttribute("message", "登録が完了しました");
		return "redirect:/records";
	}
	
	/**
	 * 指定されたIDの編集画面を表示する
	 * @param id	URLから受け取ったID
	 * @param model	画面へ渡すデータを入れる箱
	 * @param attributes	リダイレクト先へ1回だけ渡すデータを入れる箱
	 * @return	編集画面のビュー名（データがなければ一覧へリダイレクト）
	 */
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Record record = recordService.findByIdRecord(id);
		if (record == null) {
			attributes.addFlashAttribute("errorMessage", "対象のデータはありません");
			return "redirect:/records";
		}
		model.addAttribute("recordForm", RecordHelper.convertRecordForm(record));
		return "record/form";
	}
	
	/**
	 * 記録を更新する
	 * @param form	画面から受けとるデータを入れる箱
	 * @param bindingResult	チェックした結果を入れる箱
	 * @param model	画面へ渡すデータを入れる箱
	 * @param attributes	リダイレクト先に1回だけ渡すデータを入れる箱
	 * @return	一覧画面へリダイレクト（エラーがあれば編集画面のビュー名）
	 */
	@PostMapping("/update")
	public String update(@Validated RecordForm form, BindingResult bindingResult, 
			RedirectAttributes attributes) {
		if (bindingResult.hasErrors()) {
			form.setIsNew(false);
			return "record/form";
		}
		recordService.updateRecord(RecordHelper.convertRecord(form));
		attributes.addFlashAttribute("message", "データを更新しました");
		return "redirect:/records";
	}
	
	/**
	 * 指定されたIDの記録を削除する
	 * @param id	URLから受け取ったID
	 * @param attributes	リダイレクト先に1回だけ渡すデータを入れる箱
	 * @return	一覧へリダイレクト
	 */
	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Integer id, RedirectAttributes attributes) {
		recordService.deleteRecord(id);
		attributes.addFlashAttribute("message", "データを削除しました");
		return "redirect:/records";
	}
}
