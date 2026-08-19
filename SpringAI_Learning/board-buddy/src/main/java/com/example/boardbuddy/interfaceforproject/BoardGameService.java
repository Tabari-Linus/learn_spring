package com.example.boardbuddy.interfaceforproject;

import com.example.boardbuddy.dto.Answer;
import com.example.boardbuddy.dto.Question;

public interface BoardGameService {

    Answer askQuestion(Question question);
}
