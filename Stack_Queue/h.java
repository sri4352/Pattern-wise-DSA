package Stack_Queue;

import java.util.Stack;

// check for valid parenthesis(leetcode 20 and GFG practice)
public class h {
    public boolean isValid(String s) {
        Stack<Character> ans =new Stack<>();
        for (int i =0;i<s.length();i++)
        {
            char ch =s.charAt(i);
            if (ch=='[' || ch=='{' || ch=='(')
            {
                ans.push(ch);
            }
            else
            {
                if (ans.isEmpty())return false;
                char top =ans.peek();
                if ((ch == ')' && top == '(') || (ch == '}' && top == '{') || (ch == ']' && top == '[')) {
                    ans.pop();
                }
                else return false;
            }
        }
        return ans.isEmpty();
    }
}
