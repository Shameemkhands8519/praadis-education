package com.praadis.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.boot.autoconfigure.domain.EntityScan;

/**
 * @author shameem khan 
 * @since 15-08-2019
 */

@Entity
@EntityScan
@Table(name="user",catalog = "praadis_desktop_database.sqlite")
public class User {

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "user_id", updatable = false, nullable = false)
	private Integer userId;
	private String password;
	private Integer userClass;
	private String schoolName;
	private String userName;
	private String board;
	
	

	/**
	 * @return the userId
	 */
	public Integer getUserId() {
		return userId;
	}






	/**
	 * @param userId the userId to set
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}






	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}






	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}






	/**
	 * @return the userClass
	 */
	public Integer getUserClass() {
		return userClass;
	}






	/**
	 * @param userClass the userClass to set
	 */
	public void setUserClass(Integer userClass) {
		this.userClass = userClass;
	}






	/**
	 * @return the schoolName
	 */
	public String getSchoolName() {
		return schoolName;
	}






	/**
	 * @param schoolName the schoolName to set
	 */
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}






	/**
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}






	/**
	 * @param userName the userName to set
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}



	/**
	 * @return the board
	 */
	public String getBoard() {
		return board;
	}



	/**
	 * @param board the board to set
	 */
	public void setBoard(String board) {
		this.board = board;
	}



	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "User [userId=" + userId + ", password=" + password + ", userClass=" + userClass + ", schoolName="
				+ schoolName + ", userName=" + userName + ", board=" + board + "]";
	}






	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((board == null) ? 0 : board.hashCode());
		result = prime * result + ((password == null) ? 0 : password.hashCode());
		result = prime * result + ((schoolName == null) ? 0 : schoolName.hashCode());
		result = prime * result + ((userClass == null) ? 0 : userClass.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((userName == null) ? 0 : userName.hashCode());
		return result;
	}






	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		if (board == null) {
			if (other.board != null)
				return false;
		} else if (!board.equals(other.board))
			return false;
		if (password == null) {
			if (other.password != null)
				return false;
		} else if (!password.equals(other.password))
			return false;
		if (schoolName == null) {
			if (other.schoolName != null)
				return false;
		} else if (!schoolName.equals(other.schoolName))
			return false;
		if (userClass == null) {
			if (other.userClass != null)
				return false;
		} else if (!userClass.equals(other.userClass))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		if (userName == null) {
			if (other.userName != null)
				return false;
		} else if (!userName.equals(other.userName))
			return false;
		return true;
	}
	
	
	

}
