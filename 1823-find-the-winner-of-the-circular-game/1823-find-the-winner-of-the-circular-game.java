class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer> arrList = new ArrayList<>();

        for(int i = 0; i < n; i++){
            arrList.add(i+1);
        }

        k--;

        int index = 0;
        int ans = 0;

        return solFunc(arrList, n, k, index, ans);
        
    }

    public int solFunc(ArrayList<Integer> arrList, int n, int k,int index, int ans){
        if(arrList.size() == 1){
            ans = arrList.get(0);
            return ans;
        }

        int newIndex = (index + k) % arrList.size();

        arrList.remove(newIndex);

        return solFunc(arrList, n, k, newIndex, ans);
    }
}