package com.example.kakeiboapp.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.kakeiboapp.entity.CategoryTotal;
import com.example.kakeiboapp.entity.MonthlySummary;
import com.example.kakeiboapp.entity.Record;
import com.example.kakeiboapp.repository.RecordMapper;
import com.example.kakeiboapp.service.RecordService;

import lombok.RequiredArgsConstructor;

/**
 * 記録サービス実行クラス
 */
@Service
@RequiredArgsConstructor
@Transactional
public class RecordServiceImpl implements RecordService {
	
	/** DI */
	private final RecordMapper recordMapper;

	@Override
	public List<Record> findByMonth(LocalDate start, LocalDate end) {
		return recordMapper.selectByMonth(start, end);
	}

	@Override
	public Record findByIdRecord(Integer id) {
		return recordMapper.selectById(id);
	}

	@Override
	public void insertRecord(Record record) {
		recordMapper.insert(record);
	}

	@Override
	public void updateRecord(Record record) {
		recordMapper.update(record);
	}

	@Override
	public void deleteRecord(Integer id) {
		recordMapper.delete(id);
	}
	
	@Override
	public MonthlySummary findSummary(LocalDate start, LocalDate end) {
		return recordMapper.selectSummary(start, end);
	}

	@Override
	public List<CategoryTotal> findExpenseByCategory(LocalDate start, LocalDate end) {
		return recordMapper.selectExpenseByCategory(start, end);
	}

}
