class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
          Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        

        for(int i = 0;i<n-2;i++)
        { if(nums[i]>0) break;

            int m = i+1;
            int r = n-1;
            if(i>0&&nums[i]==nums[i-1]){
                continue;
            }
            while(m<r)
            {
                int sum = nums[i]+nums[m]+nums[r];

                if(sum == 0)
                {
                    res.add(Arrays.asList(nums[i],nums[m],nums[r]));
                    m++;
                    r--;
                    while(m<r&&nums[m]== nums[m-1])
                    {
                         m++;
                        
                    }
                    while(m<r &&nums[r]== nums[r+1])
                    {
                        r--;
                        
                    }

                }else{
                    if(sum>0){
                        r--;
                    }else{
                        m++;
                    }
                }

                
            }

        }
        return res;
        
    }
}
