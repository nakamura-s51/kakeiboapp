package com.example.kakeiboapp.entity;

import lombok.Data;
/**
 * カテゴリー別の合計金額Entity
 */
@Data
public class CategoryTotal {
	/** カテゴリー名 */
	private String categoryName;
	/** 合計金額 */
	private Integer total;
}
