package com.iqa2.initdata;

import com.iqa2.controller.InterviewQuestionController;
import com.iqa2.dto.InterviewQuestionDto;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class InitDataLoader {
    private final InterviewQuestionController interviewQuestionController;

//    public InitDataLoader(InterviewQuestionController interviewQuestionController) {
//        this.interviewQuestionController = interviewQuestionController;
//    }

    @PostConstruct
    public void init() {
        loadTestData();
    }

    private void loadTestData() {
        interviewQuestionController.createInterviewQuestion(new InterviewQuestionDto("Question text 1",
            "Answer text 1"));
        interviewQuestionController.createInterviewQuestion(new InterviewQuestionDto("Question text 2",
            "Answer text 2"));
        System.out.println("INFO: Test questions are loaded" + System.lineSeparator());
    }
}
