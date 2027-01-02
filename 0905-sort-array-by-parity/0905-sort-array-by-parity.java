class Solution {
    public int[] sortArrayByParity(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        int n=nums.length;
        if(n==0){
            return new int[0];
        }
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
                list.add(0,nums[i]);
            }
            else{
                list.add(nums[i]);
            }
        }
        int res[]=new int[n];
        for(int i=0 ;i<n;i++){
            res[i]=list.get(i);
        }
        return res;
        
    }
}