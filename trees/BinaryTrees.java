package trees;

import interfaces.extendsDemo.A;

import java.util.*;
public class BinaryTrees {
    public static void main(String[] args) {

        Node tree1 = new Node(1);
        tree1.left = new Node(2);
        tree1.right = new Node(3);
        tree1.right.left = new Node(4);
        tree1.right.right = new Node(5);
        ArrayList<Integer> res = (ArrayList<Integer>) boundary(tree1);
        for(int i=0;i<res.size();i++){
            System.out.print(res.get(i) +" --> ");
        }

        Node tree2 = new Node(1);
        tree2.left = new Node(2);
        tree2.right = new Node(3);
        tree2.right.left = new Node(4);
        tree2.right.right = new Node(5);


        Node tree = new Node(13);
        tree.left = new Node(10);
        tree.left.right = new Node(11);
        tree.left.left = new Node(12);
        tree.right = new Node(15);
        tree.right.left = new Node(222);
        tree.right.left.left = new Node(999);

    }

    public static List<Integer> boundary(Node root) {
        ArrayList<Integer> res = new ArrayList<>();
        if(!isLeaf(root)){
            res.add(root.data);
        }
        addLeftBoundary(root,res);
        addLeaves(root,res);
        addRightBoundary(root,res);
        return res;
    }
    private static boolean  isLeaf(Node root){
        if(root.left == null && root.right == null){
            return true;
        }
        return false;
    }
    private static void addLeftBoundary(Node root,ArrayList<Integer> res){
        Node curr = root.left;
        while(curr != null){
            if(!isLeaf(curr)){
                res.add(curr.data);
            }
            if(curr.left != null){
                curr = curr.left;
            }else{
                curr = curr.right;
            }
        }
    }
    private static void addLeaves(Node root,ArrayList<Integer> res){
        if(isLeaf(root)){
            res.add(root.data);
            return;
        }
        if(root.left != null){
            addLeaves(root.left,res);
        }
        if(root.right != null){
            addLeaves(root.right,res);
        }
    }
    private static void addRightBoundary(Node root,ArrayList<Integer> res){
        Node curr = root.right;
        ArrayList<Integer> temp = new ArrayList<>();
        while(curr != null){
            if(!isLeaf(curr)){
                temp.add(curr.data);
            }
            if(curr.right != null){
                curr = curr.right;
            }else{
                curr = curr.left;
            }
        }
        for(int i=temp.size()-1;i>=0;i--){
            res.add(temp.get(i));
        }
    }

    public static boolean identical(Node tree1,Node tree2){
        if(tree1 == null || tree2 == null){
            return tree1 == tree2;
        }
        return (tree1.data == tree2.data)
                && identical(tree1.left,tree2.left) &&
                identical(tree1.right,tree2.right);
    }

    public static int maximumPath(Node root,int[] max){
        if(root == null){
            return 0;
        }
        int left = Math.max(0,maximumPath(root.left,max));
        int right = Math.max(0,maximumPath(root.right,max));
        max[0] = Math.max(max[0],left+right+root.data);
        return root.data + Math.max(left,right);
    }

    public static int diameter(Node root,int[] max){
        if(root == null){
            return 0;
        }
        int left = diameter(root.left,max);
        int right = diameter(root.right,max);
        max[0] = Math.max(max[0],left+right);
        return Math.max(left,right)+1;
    }

    public static int balancedBinaryTree(Node root){
        if(root == null){
            return 0;
        }
        int left = balancedBinaryTree(root.left);
        int right = balancedBinaryTree(root.right);
        if(left == -1 || right == -1){
            return -1;
        }
        if(Math.abs(left-right) > 1){
            return -1;
        }
        return Math.max(left,right)+1;
    }

    public static void threeorders(Node root){
        Stack<Pair> s = new Stack<>();
        s.push(new Pair(root,1));
        List<Integer> pre = new ArrayList<>();
        List<Integer> in = new ArrayList<>();
        List<Integer> post = new ArrayList<>();
        if(root == null){
            return;
        }
        while(!s.isEmpty()){
            Pair p = s.pop();

            if(p.num == 1){
                pre.add(p.node.data);
                p.num++;
                s.push(p);
                if(p.node.left != null){
                    s.push(new Pair(p.node.left,1));
                }
            }else if(p.num == 2) {
                in.add(p.node.data);
                p.num++;
                s.push(p);
                if(p.node.right != null){
                    s.push(new Pair(p.node.right,1));
                }
            }else{
                post.add(p.node.data);
            }
        }
        System.out.println("Pre Order Traversal");
        for(int i=0;i< pre.size();i++){
            System.out.print(pre.get(i) + " ");
        }
        System.out.println("\nIn Order Traversal");
        for(int i=0;i< in.size();i++){
            System.out.print(in.get(i) + " ");
        }
        System.out.println("\nPost Order Traversal");
        for(int i=0;i< post.size();i++){
            System.out.print(post.get(i) + " ");
        }
    }

    public static List<Integer> postOrderStack(Node root){
        List<Integer> res = new ArrayList<>();
        if(root == null){
            return res;
        }
        Stack<Node> s1 = new Stack<>();
        Stack<Node> s2 = new Stack<>();
        s1.push(root);
        while (!s1.isEmpty()){
            root = s1.pop();
            s2.push(root);
            if(root.left != null){
                s1.push(root.left);
            }
            if(root.right != null){
                s1.push(root.right);
            }
        }
        while(!s2.isEmpty()){
            res.add(s2.pop().data);
        }
        return res;
    }

    public static List<Integer> inOrderStack(Node root){
        ArrayList<Integer> res = new ArrayList<>();
        if(root == null){
            return res;
        }
        Stack<Node> s = new Stack<>();
        Node node = root;
        while(true){
            if(node != null){
                s.push(node);
                node = node.left;
            }else{
                if(s.isEmpty()){
                    break;
                }
                node = s.pop();
                res.add(node.data);
                node = node.right;
            }
        }
        return res;
    }

    public static List<Integer> preorderStack(Node root){
        ArrayList<Integer> res = new ArrayList<>();
        if(root == null){
            return res;
        }
        Stack<Node> s = new Stack<>();
        s.push(root);
        while(!s.isEmpty()){
            Node curr = s.pop();
            res.add(curr.data);
            if(curr.right != null){
                s.push(curr.right);
            }
            if(curr.left != null){
                s.push(curr.left);
            }
        }
        return res;
    }

    public static void levelOrder(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node curr = q.poll();
            System.out.println(curr.data);
            if(curr.left != null){
                q.add(curr.left);
            }
            if(curr.right != null){
                q.add(curr.right);
            }
        }
    }

    public static int sumOfNode(Node root){
        if(root == null){
            return 0;
        }
        int left = sumOfNode(root.left);
        int right = sumOfNode(root.right);
        return left+right+root.data;
    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }
        int left = height(root.left);
        int right = height(root.right);
        return Math.max(left,right)+1;
    }

    public static int countNode(Node root){
        if(root == null){
            return 0;
        }
        int left = countNode(root.left);
        int right = countNode(root.right);
        return left+right+1;
    }

    //pre order traversal
    public static void preOrder(Node root){
        //base case
        if(root == null){
            return;
        }
        System.out.println(root.data);
        preOrder(root.left);
        preOrder(root.right);
    }

    //In order traversal
    public static void inOrder(Node root){
        //base case
        if(root == null){
            return;
        }
        inOrder(root.left);
        System.out.println(root.data);
        inOrder(root.right);
    }

    //post order traversal
    public static void postOrder(Node root){
        //base case
        if(root == null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.data);
    }

}

class Node{
    int data;
    Node left;
    Node right;

    Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Pair{
    Node node;
    int num;

    Pair(Node root,int num){
        this.node = root;
        this.num = num;
    }
}