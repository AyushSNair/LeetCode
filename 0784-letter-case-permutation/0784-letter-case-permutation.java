class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();

        StringBuilder ip = new StringBuilder(s);
        StringBuilder op = new StringBuilder();

        solFunc(result, ip, op);

        return result;
    }

    public List<String> solFunc(List<String> result, StringBuilder ip, StringBuilder op){
        if(ip.length() == 0){
            result.add(op.toString());
            return result;
        }

        char c = ip.charAt(0);

        if(Character.isDigit(c)){
            StringBuilder ip1 = new StringBuilder(ip);
            StringBuilder op1 = new StringBuilder(op);

            op1.append(c);
            ip1.deleteCharAt(0);

            solFunc(result, ip1, op1);
        }
        else{
            StringBuilder ip1 = new StringBuilder(ip);
            StringBuilder op1 = new StringBuilder(op);

            op1.append(Character.toLowerCase(c));
            ip1.deleteCharAt(0);

            solFunc(result, ip1, op1);

            StringBuilder ip2 = new StringBuilder(ip);
            StringBuilder op2 = new StringBuilder(op);
 
            op2.append(Character.toUpperCase(c));
            ip2.deleteCharAt(0);

            solFunc(result, ip2, op2);
        }
        return result;
    }
}