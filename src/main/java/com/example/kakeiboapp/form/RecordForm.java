package com.example.kakeiboapp.form;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 記録フォーム
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecordForm {
	/** 記録の番号 */
	private Integer id;
	
	/** 日付 */
	@NotNull(message = "日付を入力してください")
	@DateTimeFormat(iso = ISO.DATE)  // ISO.DATE：「年-月-日 の形。日付を送ったときに変換エラーになることがあるため付ける
	private LocalDate recordDate;
	
	/** カテゴリーID */
	@NotNull(message = "カテゴリーを選択してください")
	private Integer categoryId;
	
	/** 金額 */
	@NotNull(message = "金額を入力してください")
	@Min(value = 1, message= "金額は{value}円以上で入力してください")
	@Max(value = 10_000_000, message = "金額は{value}円以下で入力してください")
	private Integer amount;
	
	/** メモ */
	@Size(max = 100, message = "メモは{max}文字以内で入力してください")
	private String memo;
	
	/** 新規登録・編集切り替え */
	private Boolean isNew;
}
