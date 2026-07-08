/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
import java.util.*;
class TreeNode{
    int val;
    TreeNode left,right;
    TreeNode(int val){
        left=null;
        right=null;
    }
}
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null || root.val==p.val || root.val==q.val) return root;
        TreeNode left=lowestCommonAncestor(root.left, p, q);
        TreeNode right=lowestCommonAncestor(root.right, p, q);
        if(left!=null && right!=null){
            System.out.println("LCA"+root.val);
            return root;
        }
        return left==null?right:left;
    }
}
public class Solution5 {
    public static TreeNode buildTree(int arr[]){
        if(arr.length==0) return null;
        TreeNode root=new TreeNode(arr[0]);
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        int i=1;
        while (i<arr.length) {
            TreeNode cur=q.poll();
            if(arr[i]!=-1){
                cur.left=new TreeNode(arr[i]);
                q.add(cur.left);
            }
            i++;
            if (i<arr.length && arr[i]!=-1) {
                cur.right=new TreeNode(arr[i]);
                q.add(cur.right);
            }
            i++;
        }
        return root;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        TreeNode root=buildTree(arr);
        TreeNode p=new TreeNode(sc.nextInt());
        TreeNode q=new TreeNode(sc.nextInt());
        System.out.println(new Solution().lowestCommonAncestor(root,p,q).val);
    }
}
