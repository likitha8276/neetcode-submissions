class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root==null)
        return res;
        q.add(root);
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> curr = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode current = q.poll();
                curr.add(current.val);
                if(current.left!=null)
                q.add(current.left);
                if(current.right!=null)
                q.add(current.right);
            }
            res.add(curr);
        }
        return res;
    }
}
