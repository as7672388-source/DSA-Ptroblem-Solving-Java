
import java.util.LinkedList;
import java.util.Queue;
public class BinaryTree {
   private static class Node {
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            this.left  = null;
            this.right = null;
        }
    }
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

    // Build tree PriOrder;
    static  class BinaryTrees {
        static int idx = -1;
        public static Node buildTree(int[] nodes){
            idx ++;
            if (nodes[idx] == -1){
                return  null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

  }
  // Preorder Traversal  =
//    public static int PreTraversal(Node root){
//        if (root == null){
//            return;
//        }
//
//        System.out.println(root.data+" ");
//        PreTraversal(root.left);
//        PreTraversal(root.right);
    //PostOrderTraversal

//    }

    // Inorder Traversal;
    public static void InorderTra(Node root){
        if (root == null){
            return;
        }
        InorderTra(root.left);
        System.out.print(root.data+ " ");
        InorderTra(root.right);

    }
//PostOrderTraversal
    public static void postOrderTraversal(Node root){
        if (root == null)
        {
            return;
        }
           postOrderTraversal(root.left);
        System.out.print(root.data);
            postOrderTraversal(root.right);
    }
    //LEVEL ORDER TRAVERSAL;
    public static void levelOrderTraV(Node root){
        if (root == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (!q.isEmpty()){
            Node currNode =q.remove();
            if (currNode == null){
                System.out.println();
                if (q.isEmpty()){
                    break;
                }else {
                    q.add(null);
                }
            }else {
                System.out.print(currNode.data+" ");
                if (currNode.right != null){
                    q.add(currNode.right);

                }
            }
        }

    }
    //

    // Count of Nodes
    public static int countOFNodes(Node root){
        if (root == null){
            return  0;
        }
        int leftNodes = countOFNodes(root.left);
        int rightNodes = countOFNodes(root.right);
        return leftNodes + rightNodes;
    }
    //LEVEL ORDER TRAVERSAL;
    // Count of Nodes
 //   Sum of Nodes;   time complx O(n)
    public static int sumOfNodes(Node root){
        if (root ==null){
            return 0;
        }
        int leftSum = sumOfNodes(root.left);
        int rightSum = sumOfNodes(root.right);
        return leftSum+rightSum+ root.data;
    }
    //LEVEL ORDER TRAVERSAL;
    // Count of Nodes
    //   Sum of Nodes;
    // Height of tree;      O(n);
    public static int height(Node root){
        if (root == null){
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        int myHeight = Math.max(leftHeight,rightHeight) +1;
        return myHeight;
    }
    //LEVEL ORDER TRAVERSAL;
    // Count of Nodes
    //   Sum of Nodes;
    // Height of tree;
    // Diameter of a tree;
    //Number of Nodes in the longest path between any 2 nodes;
     public static int DiaMeter(Node root){
        if (root == null){
            return 0;
        }

        int Diam1 = DiaMeter(root.left);
        int Diam2 = DiaMeter(root.right);
        int Diam3 = height(root.left) + height(root.right)+1;

        return Math.max(Diam3,Math.max(Diam1,Diam2));
     }
    //LEVEL ORDER TRAVERSAL;
    // Count of Nodes
    //   Sum of Nodes;
    // Height of tree;
    // Diameter of a tree;
    //Number of Nodes in the longest path between any 2 nodes;
     // Diameter of a tree = Approach 2;
    static class TreInfo{
        int ht;
        int dima;

        TreInfo(int ht, int dima){
            this.ht =ht;
            this.dima =dima;

        }
     }
     // DiaMeter2
public static TreInfo diameter2(Node root){
        if (root == null){
         return    new TreInfo(0,0);
        }

        TreInfo left = diameter2(root.left);
        TreInfo right = diameter2(root.right);

        int myHeight = Math.max(left.ht, right.ht) +1;
        int dai1 = left.dima;
        int dai2 = right.dima;
        int diam3 = left.ht + right.ht +1;

        int mydiam = Math.max(Math.max(dai1,dai2),diam3);
        TreInfo myInfo = new TreInfo(myHeight,mydiam);
        return myInfo;

        // SubTree of another tree;
     }
}
    public static void main(String[] args){
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree.BinaryTrees tree = new BinaryTree.BinaryTrees();
        BinaryTree.Node root = tree.buildTree(nodes);
        System.out.println(root.data+" = Build preorder tree root node");
       System.out.println(BinaryTree.countOFNodes(root));
        System.out.println(BinaryTree.sumOfNodes(root));
       System.out.println();
        System.out.print(BinaryTree.DiaMeter(root));
       BinaryTree.InorderTra(root);
        System.out.println( " = Inorder Traversal");
        BinaryTree.postOrderTraversal(root);
        System.out.println("Post order Traversal");
        BinaryTree.levelOrderTraV(root);
        System.out.println(BinaryTree.diameter2(root).dima);   // output 5;

    }



