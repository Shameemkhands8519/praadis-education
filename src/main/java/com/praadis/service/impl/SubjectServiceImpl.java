/**
 * 
 */
package com.praadis.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.praadis.bean.Subject;
import com.praadis.repository.SubjectRepository;
import com.praadis.service.SubjectService;

/**
 * @author new
 *
 */
@Service
public class SubjectServiceImpl implements SubjectService {
	
	@Autowired
	SubjectRepository subjectRepo;

	@Override
	public Subject save(Subject entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Subject update(Subject entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(Subject entity) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteInBatch(List<Subject> entities) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Subject find(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Subject> findAll() {
		return subjectRepo.findAll();
	}

}
