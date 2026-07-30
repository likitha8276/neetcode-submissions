class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        generate(nums,0,curr,res);
        return res;
    }
    public void generate(int[] nums, int start,List<Integer> curr, List<List<Integer>> res){
        if(start==nums.length){
        res.add(new ArrayList<>(curr));
        return;
        }
        curr.add(nums[start]);
        generate(nums,start+1,curr,res);
        curr.remove(curr.size()-1);
        generate(nums,start+1,curr,res);
    }
}
