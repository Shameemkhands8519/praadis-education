/**
 * 
 */
package com.praadis.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.praadis.bean.Chapter;

/**
 * @author new
 *
 */
@Repository
public interface ChapterRepository extends JpaRepository<Chapter, Integer>{

	List<Chapter> findChapetersBySubjectId(Integer chapterId);

	
}
