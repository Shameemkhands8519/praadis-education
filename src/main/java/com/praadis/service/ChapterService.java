/**
 * 
 */
package com.praadis.service;

import java.util.List;

import com.praadis.bean.Chapter;
import com.praadis.generic.GenericService;

/**
 * @author new
 *
 */

public interface ChapterService extends GenericService<Chapter>{

	List<Chapter> findChapetersBySubjectId(Integer chapterId);
	
}
