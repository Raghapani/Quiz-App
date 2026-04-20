package com.pani.quizapp.dao;

import com.pani.quizapp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question,Integer> {
    List<Question> findByCategory(String category);

    @Query(value = "select * from question q where q.category = :category order by random() limit :numq", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int numq);
}