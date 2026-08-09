package DSA_Problem_Code.Treew2;

import com.sun.source.tree.BinaryTree;

public class TreeCode {
    // Build tree PriOrder;
    // Preorder Traversal
    // Inorder Traversal;
    //LEVEL ORDER TRAVERSAL;
    // Count of Nodes
    //   Sum of Nodes;
    // Height of tree;
    // Diameter of a tree;
    //Number of Nodes in the longest path between any 2 nodes;
    // Diameter of a tree = Approach 2;

    static class priOrder{
        static class Node
        {
            int data;
            Node left;
            Node right;

            Node(int data)
            {
                this.data = data;
                this.left = null;
                this.right = null;
            }
        }
        // Build tree PriOrder;
     static class BinaryTree
        {
            static int idx = -1;
            public static Node buildTree(int nodes[])
            {
                idx++;
                if (nodes[idx] ==-1)
                {
                    return null;
                }
                Node newNode = new Node(nodes[idx]);
                newNode.left = buildTree(nodes);
                  newNode.right  =buildTree(nodes);
                return newNode;
            }
        }
        // PreOrder Traversal
        public static void PreTraversal(Node root)
        {
            if (root == null)
            {
                return;
            }
            System.out.println(root.data+" ");;
            PreTraversal(root.left);
            PreTraversal(root.right);
        }
        // inOrder Traversal;
        public static void inOrderTra(Node root){
            if (root==null){
                return;
            }
            inOrderTra(root.left);
            System.out.println(root.data+" ");
            inOrderTra(root.right);
        }
        // PostOrderTraversal
        public static void postOrderTraversal(Node root){
            if (root == null){
                return;
            }
            postOrderTraversal(root.left);
            System.out.println(root.data+" ");
            postOrderTraversal(root.right);
        }
//LEVEL ORDER TRAVERSAL;













        public static void main(String[] args) {
            int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};



        }
    }
}
