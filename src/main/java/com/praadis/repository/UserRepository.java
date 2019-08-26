package com.praadis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.praadis.bean.User;


/**
 * @author shameem
 *
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	User findByUserId(String userId);

    @Query(value = "SELECT * FROM user WHERE userName = ?1", nativeQuery = true)
	User findByUserName(String userName);
}
