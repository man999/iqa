package com.iqa2.controller;

import com.iqa2.dto.InterviewQuestionDto;
import com.iqa2.model.InterviewQuestion;
import com.iqa2.service.InterviewQuestionService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;

import java.util.List;


@RequiredArgsConstructor
@Component
public class InterviewQuestionController {

    private final InterviewQuestionService service;

//    public InterviewQuestionController(InterviewQuestionService service) {
//        this.service = service;
//    }

    public InterviewQuestion createInterviewQuestion(InterviewQuestionDto questionDto) {
        return service.create(questionDto);
    }

    public List<InterviewQuestionDto> getAllInterviewQuestions() {
        return service.getAll();
    }
}
