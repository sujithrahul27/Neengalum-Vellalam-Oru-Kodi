package com.sura.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sura.model.Question;
import com.sura.service.DaoService;

@RestController
@RequestMapping("/question")
public class QuestionsController {
	
	@Autowired
	DaoService daoService;
	@GetMapping("/allquestions")
	public List<Question> getAllQuestions() {
		return daoService.fetchAllQuestions();
	}
	
	@PostMapping("/postquestions")
	public List<Question> postAllQuestions(@RequestBody List<Question> questions){
		return daoService.putAllQuestions(questions);
	}
	
	@GetMapping("topic/{topic}")
	public List<Question> getQuestionsByTopic(@PathVariable String topic){
		return daoService.fetchByTopic(topic);
	}
}
