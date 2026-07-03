package com.mysite.sbb.answer;

import com.mysite.sbb.question.Question;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createDate;

    @ManyToOne // 답변을 통해 질문의 제목을 알기 위해 사용
    // 질문 엔티티와 연결된 속성이라는 것을 답변 엔티티에 표시해야 함
    private Question question; // 답변 클래스에서 하나의 객체가 생성될 때,
    // 어떤 질문 클래스의 객체랑 연결됐는지 알기 위해 추가하는 필드
}
