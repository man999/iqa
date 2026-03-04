package com.iqa2.service.mappers;

import com.iqa2.dto.InterviewQuestionDto;
import com.iqa2.model.InterviewQuestion;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class InterviewQuestionMapper {

    public InterviewQuestion toInterviewQuestion(InterviewQuestionDto interviewQuestionDto) {
        return new InterviewQuestion(interviewQuestionDto.getQuestion(), interviewQuestionDto.getAnswer());
    }

    public InterviewQuestionDto toInterviewQuestionDto(InterviewQuestion interviewQuestion) {
        return new InterviewQuestionDto(
            interviewQuestion.getId(),
            interviewQuestion.getQuestion(),
            interviewQuestion.getAnswer()
        );
    }
}
