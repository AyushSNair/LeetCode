class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> wrapList = new ArrayList<>();
        Set<List<Integer>> hset = new HashSet<List<Integer>>();
        ArrayList<Integer> ip = new ArrayList<Integer>();
        for(int i = 0; i < nums.length; i++){
            ip.add(nums[i]);
        }
        ArrayList<Integer> op = new ArrayList<Integer>();

        solFunc(wrapList, hset, ip, op);

       return wrapList;

    }

    public List<List<Integer>> solFunc(List<List<Integer>> wrapList, Set<List<Integer>> hset, ArrayList<Integer> ip, ArrayList<Integer> op){
        if(ip.size() == 0){
            if(!hset.contains(new ArrayList<>(op))){
                hset.add(new ArrayList<>(op));
                wrapList.add(new ArrayList<>(op));
            }
            return wrapList;
        }

        ArrayList<Integer> ip1 = new ArrayList<Integer>(ip);
        ArrayList<Integer> op1 = new ArrayList<Integer>(op);

        ip1.remove(0);
        solFunc(wrapList, hset, ip1, op1);

        ArrayList<Integer> ip2 = new ArrayList<Integer>(ip);
        ArrayList<Integer> op2 = new ArrayList<Integer>(op);

        op2.add(ip2.get(0));
        Collections.sort(op2);
        ip2.remove(0);

        solFunc(wrapList, hset, ip2, op2);
        return wrapList;
    }
}