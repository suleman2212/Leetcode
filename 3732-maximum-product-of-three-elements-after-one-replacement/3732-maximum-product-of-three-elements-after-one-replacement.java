class Solution {
    public long maxProduct(int[] nums) 
    {
        long digit=(long)Math.pow(10,5);
        System.out.println(digit);
        int n=nums.length;
        int first=Integer.MIN_VALUE;
        int sec=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            int num=Math.abs(nums[i]);
            System.out.println(num);
            if(num>Math.abs(first))
            {
                sec=first;
                first=nums[i];
            }else if(Math.abs(sec)<num)
            {
                sec=nums[i];
            }

        } 
        System.out.println(first+" "+sec);
        long ans1=first * (sec * -digit);   
        long ans2=first * (sec * digit);   
        return Math.max(ans1,ans2);
        
    }
}