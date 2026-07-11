package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class Statistics {
    private int games = 0;
    private int wins = 0;
    private int draws = 0;
    private int losses = 0;
    private int scored = 0;
    private int missed = 0;
    private int difference = 0;
    private int points = 0;

    public void updateStatistics(int scored, int missed) {
        this.games++;
        if (scored > missed){
            this.wins++;
            this.points+=3;
        } else if (scored < missed) {
            this.losses++;
        } else {
            this.draws++;
            this.points++;
        }
        this.scored += scored;
        this.missed += missed;
        this.difference += scored - missed;
    }
}
