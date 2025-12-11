package com.sep.sep_backend.progress;

import com.sep.sep_backend.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "progress")
@Getter
@Setter
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    private int overallProgressPercent;
    private int lessonsCompleted;
    private int wordsLearned;
    private int xp;
}
