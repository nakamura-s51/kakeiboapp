package com.example.kakeiboapp.entity;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * MonthlySummary の差額計算のテスト
 */
public class MonthlySummaryTest {
	
	@Test
	void 差額は収入から支出を引いた金額になる() {
		// 準備：収入と支出を入れた集計を作る
		MonthlySummary summary = new MonthlySummary();
		summary.setIncomeTotal(220_000);
		summary.setExpenseTotal(148_300);
		
		// 実行：差額を計算する
		Integer balance = summary.getBalance();
		
		// 確認：71,700 になっているか
		assertThat(balance).isEqualTo(71_700);
	}

	@Test
	void 支出の方が多いと差額がマイナスになる() {
		// 収入より支出が多い集計を準備する
		MonthlySummary summary = new MonthlySummary();
		summary.setIncomeTotal(10_000);
		summary.setExpenseTotal(12_000);
		// 実行：差額を計算する
		Integer balance = summary.getBalance();
		// 確認：-2000になっているか
		assertThat(balance).isEqualTo(-2000);
	}
	@Test
	void 収入と支出がない場合差額は0円になる() {
		MonthlySummary summary = new MonthlySummary();
		summary.setIncomeTotal(0);
		summary.setExpenseTotal(0);
		
		Integer balance = summary.getBalance();
		// 実行・確認：計算した差額が0円であるか
		assertThat(balance).isEqualTo(0);
	}
}
