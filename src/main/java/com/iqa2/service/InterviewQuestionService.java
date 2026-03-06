package com.iqa2.service;

import com.iqa2.dao.InterviewQuestionStorage;
import com.iqa2.dto.InterviewQuestionDto;
import com.iqa2.model.InterviewQuestion;
import com.iqa2.service.mappers.InterviewQuestionMapper;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class InterviewQuestionService {

    private final InterviewQuestionMapper interviewQuestionMapper;
    private final InterviewQuestionStorage storage;

//    public InterviewQuestionService(InterviewQuestionMapper interviewQuestionMapper, InterviewQuestionStorage storage) {
//        this.interviewQuestionMapper = interviewQuestionMapper;
//        this.storage = storage;
//    }

    public InterviewQuestion create(InterviewQuestionDto questionDto) {
        InterviewQuestion interviewQuestion = interviewQuestionMapper.toInterviewQuestion(questionDto);
        return storage.createInterviewQuestion(interviewQuestion);
    }

    public List<InterviewQuestionDto> getAll() {
        List<InterviewQuestion> questions = storage.getAll();
        return questions.stream()
            .map(interviewQuestionMapper::toInterviewQuestionDto)
            .toList();
    }
}
