package com.sura.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sura.model.Question;
@Repository
public interface QuestionsRepo extends JpaRepository<Question, Long> {
	public List<Question> findByTopicIgnoreCase(String topic);
}
