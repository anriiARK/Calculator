package com.example.calculator.helpers;

import java.util.Deque;
import java.util.List;
import java.util.ListIterator;

public class LongMath {

    private LongMath() {}

    public static String CalculateLongEquation(String Equation)
    {
        StringBuilder equation = new StringBuilder(Equation);
        List<String> RPN = ReversePolishNotation.getRPN(equation);

        int idx = 0;
        while(RPN.size() > 1)
        {
            String cur = RPN.get(idx);
            if (cur.equals("+") ||
                cur.equals("-") ||
                cur.equals("*") ||
                cur.equals("/"))
            {
                String a = RPN.get(idx - 2);
                String b = RPN.get(idx - 1);


                RPN.set(idx, switch (cur)
                {
                    case "+" -> LongMath.Addition(a, b);
                    case "-" -> LongMath.Substraction(a, b);
                    case "*" -> LongMath.Multiply(a, b);
                    case "/" -> LongMath.Division(a, b);
                    default -> "";
                });
                RPN.remove(idx - 1);
                RPN.remove(idx - 2);
                idx -= 2;
            }
            idx++;
        }

        return RPN.get(0);
    }

    public static int comp(String a, String b)
    {
        if (a.length() > b.length())
            return 1;
        else if (a.length() < b.length())
            return -1;
        else
        {
            for (int i = 0; i < a.length(); i++)
            {
                if (a.charAt(i) > b.charAt(i))
                    return 1;
                else if (a.charAt(i) < b.charAt(i))
                    return -1;
            }
        }

        return 0;
    }

    public static String Addition(String a, String b)
    {
        StringBuilder ans = new StringBuilder();

        if (a.charAt(0) == '-')
            return LongMath.Substraction(b, a.substring(1));
        if (b.charAt(0) == '-')
            return LongMath.Substraction(a, b.substring(1));


        if (comp(a, b) == -1) {
            String c = a;
            a = b;
            b = c;
        }

        int i = a.length() - 1;
        int j = b.length() - 1;
        int k = 0;
        while(j >= 0) {

            int x = a.charAt(i) - '0';
            int y = b.charAt(j) - '0';

            if (x + y + k < 10)
                ans.insert(0, x + y + k);
            else
                ans.insert(0, (x + y + k) % 10);

            k = (x + y + k) / 10;

            i--;
            j--;
        }

        while (i >= 0)
        {
            int x = a.charAt(i) - '0';

            if (x + k < 10)
                ans.insert(0, x + k);
            else
                ans.insert(0, (x + k) % 10);

            k = (x + k) / 10;

            i--;
        }

        if (k > 0)
            ans.insert(0, k);

        return ans.toString();
    }

    public static String Substraction(String a, String b)
    {
        StringBuilder ans = new StringBuilder();

        if (a.charAt(0) == '-')
        {
            String tmp = LongMath.Addition(a.substring(1), b);
            if (tmp.charAt(0) == '-')
                return tmp.substring(1);
            else
                return "-" + tmp;
        }
        else if (b.charAt(0) == '-')
            return LongMath.Addition(a, b.substring(1));

        Boolean minus = false;
        if (comp(a, b) == -1) {
            String c = a;
            a = b;
            b = c;
            minus = true;
        }

        int i = a.length() - 1;
        int j = b.length() - 1;
        int k = 0;
        while(j >= 0) {

            int x = a.charAt(i) - '0';
            int y = b.charAt(j) - '0';

            if (x - k >= y)
            {
                ans.insert(0, x - k - y);
                k = 0;
            }
            else
            {
                ans.insert(0, 10 + x - k - y);
                k = 1;
            }

            i--;
            j--;
        }

        while(i >= 0)
        {
            int x = a.charAt(i) - '0';

            if (x - k >= 0)
            {
                ans.insert(0, x - k);
                k = 0;
            }
            else
            {
                ans.insert(0, 10 + x - k);
                k = 1;
            }

            i--;
        }

        while(ans.length() > 1 && ans.charAt(0) == '0')
            ans.deleteCharAt(0);

        if (minus) {
            if (ans.charAt(0) == '-')
                ans.deleteCharAt(0);
            else
                ans.insert(0, '-');
        }
        return ans.toString();
    }

    public static String Multiply(String a, String b)
    {
        StringBuilder ans = new StringBuilder();
        int n = a.length();
        int m = b.length();
        for (int k = 0; k < n + m; k++)
            ans.insert(0, 0);
        for(int i = n - 1; i >= 0; i--)
        {
            for(int j = m - 1; j >= 0; j--)
            {
                int tmp = (a.charAt(i) - '0') * (b.charAt(j) - '0') + (ans.charAt(i + j + 1) - '0');
                ans.setCharAt(i + j + 1, (char)(tmp % 10 + '0'));
                ans.setCharAt(i + j, (char)(tmp / 10 + '0'));
            }
        }

        return ans.toString();
    }

    public static String Division(String a, String b)
    {
        String ans = "gayofartuliaaahhhhhhhh";

        return ans;
    }
    public static String Percent(String a)
    {
        String ans = "";

        return ans;
    }
}
