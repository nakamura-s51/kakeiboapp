package com.example.kakeiboapp.entity;

import lombok.Data;

/**
 * 月の集計Entity
 * 集計結果を入れるためだけのクラス
 */
@Data
public class MonthlySummary {

	/** 収入合計 */
	private Integer incomeTotal;
	
	/** 支出合計 */
	private Integer expenseTotal;
	
	/** 差額（収入 - 支出）を計算して返す */
	public Integer getBalance() {
		return incomeTotal - expenseTotal;
	}
}
