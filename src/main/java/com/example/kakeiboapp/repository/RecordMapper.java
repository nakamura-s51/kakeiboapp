package com.example.kakeiboapp.repository;

import java.time.LocalDate;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.hibernate.validator.constraints.ParameterScriptAssert;

import com.example.kakeiboapp.entity.CategoryTotal;
import com.example.kakeiboapp.entity.MonthlySummary;
import com.example.kakeiboapp.entity.Record;

/**
 * 記録Mapper
 */
@Mapper
public interface RecordMapper {
	/** 全件検索 */
	public List<Record> selectByMonth(@Param("start") LocalDate start, @Param("end") LocalDate end);
	
	/** 1件検索 */
	public Record selectById(Integer id);
	
	/** 登録 */
	public void insert(Record record);
	
	/** 更新 */
	public void update(Record record);
	
	/** 削除 */
	public void delete(Integer id);
	
	/** 月の集計 */
	public MonthlySummary selectSummary(@Param("start") LocalDate start, @Param("end") LocalDate end);
	
	/** 月のカテゴリーごとの合計 */
	public List<CategoryTotal> selectExpenseByCategory(@Param("start") LocalDate start, @Param("end") LocalDate end);
}
