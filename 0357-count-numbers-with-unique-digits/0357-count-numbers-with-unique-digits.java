class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        int[] arr={9,9,8,7,6,5,4,3,2,1};
        int res=0;
        for(int i=0;i<=n;i++){
            int uni=1;
              for(int j=0;j<i;j++){
                uni=uni*arr[j];
              }
                res=res+uni;
        }
        return res;
    }
}