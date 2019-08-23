/**
 * 
 */
package com.praadis.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author shameem
 *
 */
@Entity
@Table(name = "chapter", catalog = "praadis_desktop_database.sqlite")
public class Chapter {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "chapter_id", updatable = false, nullable = false)
	private Integer chapterId;
	private Integer subjectId;
	private String chapterName;
	private String chapterImg;

	public Integer getChapterId() {
		return chapterId;
	}

	public void setChapterId(Integer chapterId) {
		this.chapterId = chapterId;
	}

	public Integer getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Integer subjectId) {
		this.subjectId = subjectId;
	}

	public String getChapterName() {
		return chapterName;
	}

	public void setChapterName(String chapterName) {
		this.chapterName = chapterName;
	}

	public String getChapterImg() {
		return chapterImg;
	}

	public void setChapterImg(String chapterImg) {
		this.chapterImg = chapterImg;
	}

}
