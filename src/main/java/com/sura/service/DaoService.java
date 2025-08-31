package com.sura.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sura.Repository.QuestionsRepo;
import com.sura.model.Question;

@Service
public class DaoService {
	
	@Autowired
	QuestionsRepo questionsRepo;

	public List<Question> fetchAllQuestions(){
		return questionsRepo.findAll();
	}
	
	public List<Question> putAllQuestions(List<Question> questions){
		questionsRepo.saveAll(questions);
		for(Question question : questions) System.out.println(question);
		return questions;
	}
	
	public List<Question> fetchByTopic(String topic){
		return questionsRepo.findByTopicIgnoreCase(topic);
	}
	
}
