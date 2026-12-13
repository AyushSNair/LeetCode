class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        int open = n;
        int closed = n;

        StringBuilder op = new StringBuilder();

        solFunc(result, open, closed, op);
        return result;
    }

    public List<String> solFunc(List<String> result, int open, int closed, StringBuilder op){
        if(open == 0 && closed == 0){
            result.add(op.toString());
            return result;
        }

        if(open == closed){
            int open1 = open - 1;
            int closed1 = closed;
            StringBuilder op1 = new StringBuilder(op);

            op1.append('(');

            solFunc(result, open1, closed1, op1);
        }
        else if(open != 0 && open < closed){
            int open1 = open - 1;
            int closed1 = closed;
            StringBuilder op1 = new StringBuilder(op);

            op1.append('(');

            solFunc(result, open1, closed1, op1);

            int open2 = open;
            int closed2 = closed - 1;
            StringBuilder op2 = new StringBuilder(op);
            op2.append(')');
            solFunc(result, open2, closed2, op2);
        }
        else if(open == 0 && closed != 0){
            int open1 = open;
            int closed1 = closed - 1;
            StringBuilder op1 = new StringBuilder(op);
            op1.append(')');
            solFunc(result, open1, closed1, op1);
        }

        return result;
    }
}