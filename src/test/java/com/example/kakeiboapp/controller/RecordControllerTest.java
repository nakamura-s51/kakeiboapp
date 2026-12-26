package com.example.kakeiboapp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.kakeiboapp.entity.MonthlySummary;
import com.example.kakeiboapp.service.CategoryService;
import com.example.kakeiboapp.service.RecordService;

/**
 * RecordController のテスト（Service はニセモノに差し替える）
 */
// RecordController だけを動かすテスト
@WebMvcTest(RecordController.class)
public class RecordControllerTest {

	// テスト用の偽ブラウザ
	@Autowired
	private MockMvc mockMvc;

	// SpringのなかのRecordServiceとCategoryServiceをニセモノに差し替える
	@MockitoBean
	private RecordService recordService;
	@MockitoBean
	private CategoryService categoryService;

	@Test
	void 月を指定するとその月の最初の日から最後の日までで検索する() throws Exception {
		// 準備：集計は0円のものを返すようにする（nullだと画面でエラーになるため）
		MonthlySummary summary = new MonthlySummary();
		summary.setIncomeTotal(0);
		summary.setExpenseTotal(0);
		// any()：「どんな値でもOK」。findSummary がどの日付で呼ばれても、この summary を返す
		when(recordService.findSummary(any(), any())).thenReturn(summary);

		// 実行：2026年2月を指定して一覧を開く(param("month", "2026-02")：URL に ?month=2026-02 を付けてアクセス)
		mockMvc.perform(get("/records").param("month", "2026-02"))
				.andExpect(status().isOk())
				.andExpect(view().name("record/list"));

		// 確認：2月1日〜2月28日で検索しているか
		verify(recordService).findByMonth(LocalDate.of(2026, 02, 01), LocalDate.of(2026, 02, 28));
	}
	
	@Test
	void うるう年の2月を指定すると2月1日から29日までを検索する() throws Exception {
		// 準備：集計は0円のものを返すようにする（nullだと画面でエラーになるため）
		MonthlySummary summary = new MonthlySummary();
		summary.setIncomeTotal(0);
		summary.setExpenseTotal(0);
		// any()：「どんな値でもOK」。findSummary がどの日付で呼ばれても、この summary を返す
		when(recordService.findSummary(any(), any())).thenReturn(summary);

		// 実行：うるう年の2028年2月を指定して一覧を開く
		mockMvc.perform(get("/records").param("month", "2028-02"))
				.andExpect(status().isOk())
				.andExpect(view().name("record/list"));

		// 確認：2月1日〜2月29日で検索しているか
		verify(recordService).findByMonth(LocalDate.of(2028, 02, 01), LocalDate.of(2028, 02, 29));
	}
}
