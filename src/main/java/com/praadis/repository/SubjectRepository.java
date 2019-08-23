package com.praadis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.praadis.bean.Subject;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {

}
