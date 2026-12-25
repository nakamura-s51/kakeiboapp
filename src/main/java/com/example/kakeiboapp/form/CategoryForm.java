package com.example.kakeiboapp.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * カテゴリーフォーム
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryForm {
	/** カテゴリーID */
	private Integer id;
	
	/** 名前 */
	@NotBlank(message = "カテゴリー名を入力してください")
	@Size(max = 20, message = "カテゴリー名は{max}文字以内で入力してください")
	private String name;
	
	/** 収入か支出か */
	@NotBlank(message = "収入か支出どちらか選択してください")
	private String type;
	
	/** 新規登録・編集 */
	private Boolean isNew;
}

