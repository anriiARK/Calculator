package com.example.calculator.helpers;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class ReversePolishNotation {

    private static Map<Character, Integer> OperandPriority = new HashMap<Character, Integer>();

    static {
        OperandPriority.put('+', 0);
        OperandPriority.put('-', 0);
        OperandPriority.put('*', 1);
        OperandPriority.put('/', 1);
        OperandPriority.put('(', 2);
        OperandPriority.put(')', 2);
    }

    public static List<String> getRPN(StringBuilder equation)
    {
        if (equation.charAt(0) == '-')
            equation.insert(0, '0');

        StringBuilder number = new StringBuilder();
        List<String> RPN = new ArrayList<>();
        Deque<Character> stack = new ArrayDeque<>();

        int n = equation.length();
        for (int i = 0; i < n; i++)
        {
            char cur = equation.charAt(i);
            if (Character.isDigit(cur))
                number.append(cur);
            else
            {
                RPN.add(number.toString());
                number.setLength(0);
                while(!stack.isEmpty() && OperandPriority.get(cur) <= OperandPriority.get(stack.peek()))
                {
                    RPN.add(stack.peek().toString());
                    stack.poll();
                }
                stack.push(cur);
            }
        }

        RPN.add(number.toString());
        while(!stack.isEmpty())
        {
            RPN.add(stack.peek().toString());
            stack.poll();
        }

        return RPN;
    }

}
