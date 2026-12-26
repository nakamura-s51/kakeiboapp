package com.example.kakeiboapp.form;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

/**
 * RecordFormの入力チェックのテスト
 */
public class RecordFormTest {
	
	// 入力チェックを実行してくれる道具
	private Validator validator;
	
	// 各テストの前に、毎回実行される準備
	@BeforeEach
	void setUp() {
		validator = Validation.buildDefaultValidatorFactory().getValidator();
	}
	
	// 正しいフォームを作るメソッド
	private RecordForm validForm() {
		RecordForm form = new RecordForm();
		form.setId(1);
		form.setRecordDate(LocalDate.of(2026, 1, 1));
		form.setCategoryId(1);
		form.setAmount(100);
		form.setMemo("メモ");
		form.setIsNew(true);
		return form;
	}
	
	@Test
	void 正しい入力はエラーにならない() {
		// 準備：正しい値を入れたFormを作る
		RecordForm form = validForm();
		// ConstraintViolation：違反の1件分の情報  <RecordForm>：「RecordFormの違反」という印
		// .validate(...) この「...」を、ついているルールでチェックしてとお願いする
		// 実行：入力チェックをする（エラーがあればviolationに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが0件であること
		assertThat(violations).isEmpty();
	}
	
	@Test
	void 日付がnullの場合エラーになる() {
		// 日付がnullのformを準備する
		RecordForm form = validForm();
		form.setRecordDate(null);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが1件であること
		assertThat(violations).hasSize(1);
	}
	
	@Test
	void カテゴリーIDがnullの場合エラーになる() {
		// カテゴリーIDがnullのformを準備する
		RecordForm form = validForm();
		form.setCategoryId(null);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが1件であること
		assertThat(violations).hasSize(1);
	}
	
	@Test
	void 金額がnullの場合エラーになる() {
		// 金額がnullのformを準備する
		RecordForm form = validForm();
		form.setAmount(null);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが1件であること
		assertThat(violations).hasSize(1);
	}
	
	@Test
	void 金額が0円の場合エラーになる() {
		// 金額が0円のformを準備する
		RecordForm form = validForm();
		form.setAmount(0);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが1件であること
		assertThat(violations).hasSize(1);
	}
	
	@Test
	void 金額が1円の場合エラーにならない() {
		// 金額が1円のformを準備する
		RecordForm form = validForm();
		form.setAmount(1);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが0件であること
		assertThat(violations).isEmpty();
	}
	
	@Test
	void 金額が10_000_000円の場合エラーにならない() {
		// 金額が10,000,000円のformを準備する
		RecordForm form = validForm();
		form.setAmount(10_000_000);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが0件であること
		assertThat(violations).isEmpty();
	}
	
	@Test
	void 金額が10_000_001円の場合エラーになる() {
		// 金額が10,000,000円のformを準備する
		RecordForm form = validForm();
		form.setAmount(10_000_001);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが1件であること
		assertThat(violations).hasSize(1);
	}
	
	@Test
	void メモがnullの場合エラーにならない() {
		// メモがnullのformを準備する
		RecordForm form = validForm();
		form.setMemo(null);
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが0件であること
		assertThat(violations).isEmpty();
	}
	
	@Test
	void メモが100文字の場合エラーにならない() {
		// メモが100文字のformを準備する
		RecordForm form = validForm();
		form.setMemo("あ".repeat(100));
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが0件であること
		assertThat(violations).isEmpty();
	}

	@Test
	void メモが101文字の場合エラーになる() {
		// メモが101文字のformを準備する
		RecordForm form = validForm();
		form.setMemo("あ".repeat(101));
		// 実行：入力チェックをする（エラーがあればviolationsに入る）
		Set<ConstraintViolation<RecordForm>> violations = validator.validate(form);
		// 確認：エラーが1件であること
		assertThat(violations).hasSize(1);
	}
}
