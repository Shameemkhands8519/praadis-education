/**
 * 
 */
package com.praadis.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.praadis.bean.Chapter;
import com.praadis.repository.ChapterRepository;
import com.praadis.service.ChapterService;

/**
 * @author new
 *
 */
@Service
public class ChapterServiceImpl implements ChapterService{
	
	@Autowired
	ChapterRepository chapterRepository;

	@Override
	public Chapter save(Chapter entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Chapter update(Chapter entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(Chapter entity) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteInBatch(List<Chapter> entities) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Chapter find(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Chapter> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Chapter> findChapetersBySubjectId(Integer chapterId) {
		return chapterRepository.findChapetersBySubjectId(chapterId);
	}

}
