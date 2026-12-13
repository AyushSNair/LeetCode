class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> wrapList = new ArrayList<>();

        ArrayList<Integer> ip = new ArrayList<>();
        ArrayList<Integer> op = new ArrayList<>();

        for(int i = 0; i < candidates.length; i++){
            ip.add(candidates[i]);
        }

        int sum = 0;

        solFunc(wrapList, ip, op, sum, target);

        return wrapList;
    }

    public List<List<Integer>> solFunc(List<List<Integer>> wrapList, ArrayList<Integer> ip, ArrayList<Integer> op, int sum, int target){
        //base condition
        if(sum == target){
            wrapList.add(new ArrayList<>(op));
            return wrapList;
        }

        if(sum > target){
            return wrapList;
        }

        if(ip.size() == 0){
            return wrapList;
        }

        ArrayList<Integer> ip1 = new ArrayList<>(ip);
        ArrayList<Integer> op1 = new ArrayList<>(op);

        ip1.remove(0);

        solFunc(wrapList, ip1, op1, sum, target);

        ArrayList<Integer> ip2 = new ArrayList<>(ip);
        ArrayList<Integer> op2 = new ArrayList<>(op);

        op2.add(ip2.get(0));
        sum += ip2.get(0);

        solFunc(wrapList, ip2, op2, sum, target);
        return wrapList;

    }
}