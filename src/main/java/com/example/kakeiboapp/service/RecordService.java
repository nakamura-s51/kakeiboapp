package com.example.kakeiboapp.service;

import java.time.LocalDate;
import java.util.List;

import com.example.kakeiboapp.entity.CategoryTotal;
import com.example.kakeiboapp.entity.MonthlySummary;
import com.example.kakeiboapp.entity.Record;

/**
 * 記録サービス
 */
public interface RecordService {

	/** 指定された月の記録を取得する */
	public List<Record> findByMonth(LocalDate start, LocalDate end);
	
	/** 指定されたIDの記録を1件取得する */
	public Record findByIdRecord(Integer id);
	
	/** 記録を登録する */
	public void insertRecord(Record record);
	
	/** 記録を更新する */
	public void updateRecord(Record record);
	
	/** 指定されたIDの記録を削除する */
	public void deleteRecord(Integer id);

	/** 指定された月の集計を取得する */
	public MonthlySummary findSummary(LocalDate start, LocalDate end);
	
	/** 指定された月のカテゴリー別の合計を取得する */
	public List<CategoryTotal> findExpenseByCategory(LocalDate start, LocalDate end);
}
