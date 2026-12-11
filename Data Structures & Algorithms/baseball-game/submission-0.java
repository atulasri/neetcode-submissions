class Solution {
    public int calPoints(String[] operations) 
    {
        int numend = 0;
        int total = 0;
        Stack<Integer> stack = new Stack<Integer>();

        for (int i = 0; i < operations.length; i++)
        {
            if (operations[i].equals("+"))
            {
                int num1 = stack.peek();
                stack.pop();
                int num2 = stack.peek();
                stack.push(num1);
                stack.push(num1 + num2);
            }
            else if (operations[i].equals("D"))
            {
                int num = stack.peek();
                stack.push(2*num);
            }
            else if (operations[i].equals("C"))
            {
                stack.pop();
            }
            else
            {
                stack.push(Integer.parseInt(operations[i]));
            }
        }

        while (!stack.isEmpty())
        {
            numend = stack.peek();
            stack.pop();
            total += numend;
        }

        return total;
    }
}