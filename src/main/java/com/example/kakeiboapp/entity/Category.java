package com.example.kakeiboapp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * カテゴリーBean
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
	/** 番号 */
	private Integer id;
	/** 名前 */
	private String name;
	/** 収入か支出か */
	private String type;
}
