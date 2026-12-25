package com.example.kakeiboapp.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 記録Bean
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Record {
	/** 番号 */
	private Integer id;
	/** 日付 */
	private LocalDate recordDate;
	/** カテゴリーID */
	private Integer categoryId;
	/** 金額（円） */
	private Integer amount;
	/** メモ */
	private String memo;
	/** 登録日時 */
	private LocalDateTime createdAt;
	/** 更新日時 */
	private LocalDateTime updatedAt;
	/** カテゴリー名（JOINで取ってくる。表示用） */
	private String categoryName;
	/** 収入か支出か（JOINで取ってくる。表示用） */
	private String categoryType;

}
