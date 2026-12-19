package com.example.calculator.helpers;

public class EquationModel {
    private int id;
    private String expression;
    private String answer;
    //private String date;

    public EquationModel(int id, String expression, String answer /*, String date*/) {
        this.id = id;
        this.expression = expression;
        this.answer = answer;
        //this.date = date;
    }

    public int getId() { return id; }
    public String getExpression() { return expression; }
    public String getAnswer() { return answer; }
    //public String getDate() { return date; }
}
