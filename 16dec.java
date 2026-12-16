class Solution {
    public int longestSubarray(int[] nums) {
        int l = nums.length;
        if(l==1) return 1;
        int ans1[]= new int[l];
        int ans2[] = new int[l];

        ans1[0]=1;
        for(int i=1; i<l; i++){
            if(nums[i]>=nums[i-1]) ans1[i]=ans1[i-1]+1;
            else ans1[i]=1;
            
        }
        ans2[l-1] =1;
        for(int i=l-2; i>=0; i--){
            if(nums[i]<= nums[i+1]) ans2[i]= ans2[i+1]+1;
            else ans2[i]=1;
        }
        int res = 1;
        for(int i=0; i<l; i++){
            res= Math.max(res,ans1[i]);
        }
        for(int i=0; i<l; i++){
            if(i>0){
                res=Math.max(res,ans1[i-1]+1);
            }
            if(i<l-1){
                res=Math.max(res,1+ans2[i+1]);
            }
            if(i>0 && i<l-1){
                if(nums[i-1]<=nums[i+1]){
                    res=Math.max(res,ans1[i-1]+1+ans2[i+1]);
                }
            }
        }
        return res;
    }
}