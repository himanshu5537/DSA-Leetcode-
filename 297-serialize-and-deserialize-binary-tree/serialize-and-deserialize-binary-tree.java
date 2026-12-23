/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) {
        return "";
    }

    StringBuilder sb = new StringBuilder();

    Queue<TreeNode> q = new LinkedList<>();
    q.offer(root);

    while (!q.isEmpty()) {

        TreeNode temp = q.poll();
        if(sb.length()>0) sb.append(",");
        if (temp == null) {
            sb.append("null");        }
       else{
          sb.append(temp.val);
          q.offer(temp.left);
          q.offer(temp.right);
       }
    }

    return sb.toString();
}

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data==null||data.isEmpty()) return null;
        String[]split=data.split(",");
        TreeNode root=new TreeNode(Integer.parseInt(split[0]));
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        int j=1;
        while(!q.isEmpty()){
            TreeNode temp = q.poll();
        if(j < split.length && !split[j].equals("null")) {
            temp.left = new TreeNode(Integer.parseInt(split[j]));
            q.offer(temp.left);
        }
        j++;

        if(j < split.length && !split[j].equals("null")) {
            temp.right = new TreeNode(Integer.parseInt(split[j]));
            q.offer(temp.right);
        }
        j++;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));