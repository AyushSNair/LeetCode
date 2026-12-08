class Solution {
    public int kthGrammar(int n, int k) {
        
        return solveFunc(n, k);
    }

    public int solveFunc(int n, int k){
        if(n == 1 && k == 1){
            return 0;
        }
        int mid = (int)Math.pow(2,n-1) / 2;

        if(k <= mid){
            return solveFunc(n-1, k);
        }

        if(k > mid){
            if(solveFunc(n-1, k - mid) == 0){
                return 1;
            }
            else{
                return 0;
            }
        }
        return -1;
    }
}