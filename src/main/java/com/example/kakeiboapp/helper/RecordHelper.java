package com.example.kakeiboapp.helper;

import com.example.kakeiboapp.form.RecordForm;
import com.example.kakeiboapp.entity.Record;

/**
 * 記録ヘルパー（EntityとFormの詰め替え係）
 */
public class RecordHelper {

	/**
	 * FormからEntityへ詰め替える
	 * @param form	画面から受け取ったデータを入れる箱
	 * @return	データベースのデータを入れる箱
	 */
	public static Record convertRecord(RecordForm form) {
		Record record = new Record();
		record.setId(form.getId());
		record.setRecordDate(form.getRecordDate());
		record.setCategoryId(form.getCategoryId());
		record.setAmount(form.getAmount());
		record.setMemo(form.getMemo());
		return record;
	}
	
	/**
	 * EntityからFormへ詰め替える
	 * @param record	データベースから受け取ったデータを入れる箱
	 * @return	画面に表示するデータを入れる箱
	 */
	public static RecordForm convertRecordForm(Record record) {
		RecordForm form = new RecordForm();
		form.setId(record.getId());
		form.setRecordDate(record.getRecordDate());
		form.setCategoryId(record.getCategoryId());
		form.setAmount(record.getAmount());
		form.setMemo(record.getMemo());
		// 編集画面に表示するためisNewをfalseで初期化
		form.setIsNew(false);
		return form;
	}
}
