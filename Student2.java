/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

/**
 *
 * @author msi
 */
// Student.java
public class Student2 {
    private String name;
    private int score;

    public Student2(String name, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score harus antara 0 dan 100");
        }
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int delta) {
        int newScore = this.score + delta;
        if (newScore < 0 || newScore > 100) {
            throw new IllegalArgumentException("Hasil penambahan score di luar batas (0–100)");
        }
        this.score = newScore;
    }

    public void reduceScore(int delta) {
        int newScore = this.score - delta;
        if (newScore < 0 || newScore > 100) {
            throw new IllegalArgumentException("Hasil pengurangan score di luar batas (0–100)");
        }
        this.score = newScore;
    }
}
