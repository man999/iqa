package com.iqa2.dao;

import com.iqa2.model.InterviewQuestion;
import org.springframework.stereotype.Component;

import java.util.List;

public interface InterviewQuestionStorage {

    InterviewQuestion createInterviewQuestion(InterviewQuestion question);

    List<InterviewQuestion> getAll();

}
