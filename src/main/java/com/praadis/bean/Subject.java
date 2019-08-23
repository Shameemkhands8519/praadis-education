package com.praadis.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="subject",catalog = "praadis_desktop_database.sqlite")
public class Subject {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "subject_id", updatable = false, nullable = false)
	private Integer subject_id;

	private Integer user_class;

	private String board;

	private String subject_name;

	private String subject_img;

	private String subject_icon;

	private String study_plan;

	public int getSubject_id() {
		return subject_id;
	}

	public void setSubject_id(int subject_id) {
		this.subject_id = subject_id;
	}

	public int getUser_class() {
		return user_class;
	}

	public void setUser_class(int user_class) {
		this.user_class = user_class;
	}

	public String getBoard() {
		return board;
	}

	public void setBoard(String board) {
		this.board = board;
	}

	public String getSubject_name() {
		return subject_name;
	}

	public void setSubject_name(String subject_name) {
		this.subject_name = subject_name;
	}

	public String getSubject_img() {
		return subject_img;
	}

	public void setSubject_img(String subject_img) {
		this.subject_img = subject_img;
	}

	public String getSubject_icon() {
		return subject_icon;
	}

	public void setSubject_icon(String subject_icon) {
		this.subject_icon = subject_icon;
	}

	public String getStudy_plan() {
		return study_plan;
	}

	public void setStudy_plan(String study_plan) {
		this.study_plan = study_plan;
	}

	@Override
	public String toString() {
		return "Subject [subject_id=" + subject_id + ", user_class=" + user_class + ", board=" + board
				+ ", subject_name=" + subject_name + ", subject_img=" + subject_img + ", subject_icon=" + subject_icon
				+ ", study_plan=" + study_plan + "]";
	}

}
