import java.util.*;

public class BST {
    public class Node {
        private int value;
        private int height;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    private Node root;

    public BST() {
    }

    public int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void display() {
        display(this.root, "Root Node:");
    }

    private void display(Node node, String details) {
        if (node == null) {
            return;
        }
        System.out.println(details + node.getValue());
        display(node.left, "Left child of " + node.getValue() + ":");
        display(node.right, "Right child of " + node.getValue() + ":");
    }

    public void insert(int value) {
        root = insert(value, root);
    }

    private Node insert(int value, Node node) {
        if (node == null) {
            node = new Node(value);
            return node;
        }
        if (value < node.value) {
            node.left = insert(value, node.left);
        } else if (value > node.value) {
            node.right = insert(value, node.right);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    public boolean balanced() {
        return balanced(root);
    }

    private boolean balanced(Node node) {
        if (node == null) {
            return true;
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
    }

    public void populate(int[] nums) {
        for (int num : nums) {
            this.insert(num);
        }
    }

    public void populatedSorted(int[] nums) {
        populatedSorted(nums, 0, nums.length);
    }

    private void populatedSorted(int[] nums, int start, int end) {
        if (start >= end) {
            return;
        }
        int mid = (start + end) / 2;
        this.insert(nums[mid]);
        populatedSorted(nums, start, mid);
        populatedSorted(nums, mid + 1, end);
    }

    public void preOrder() {
        preOrder(root);
    }

    private void preOrder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.value + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    public void inOrder() {
        inOrder(root);
    }

    private void inOrder(Node node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        System.out.print(node.value + " ");
        inOrder(node.right);
    }

    public void postOrder() {
        postOrder(root);
    }

    private void postOrder(Node node) {
        if (node == null) {
            return;
        }
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.value + " ");
    }
     /*BFS=Breadth first search  . Now when to use?? ->
  *  when answer lies near the root node
  * when you are asked to search by level
  * 
  * 
  * 
 */

    public void BFS() {
        List<List<Integer>> result = BFS(root);
        for (List<Integer> level : result) {
            System.out.println(level);
        }
    }

    private List<List<Integer>> BFS(Node node) {
        List<List<Integer>> list = new ArrayList<>();
        if (node == null) {
            return list;
        }
        Queue<Node> q = new LinkedList<>();
        q.offer(node);

        while (!q.isEmpty()) {
            int level = q.size();
            List<Integer> currlevel = new ArrayList<>(level);

            for (int i = 0; i < level; i++) {
                Node currentNode = q.poll();
                currlevel.add(currentNode.value);
                if (currentNode.left != null) {
                    q.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    q.offer(currentNode.right);
                }
            }
            list.add(currlevel);
        }
        return list;
    }

    /* right element or successor for node given */
    public Node findSuccessor(Node node, int key) {
        if (root == null) {
            return null;
        }
        Queue<Node> q = new LinkedList<>();
        q.offer(node);

        while (!q.isEmpty()) {
            Node currentNode = q.poll();

            if (currentNode.left != null) {
                q.offer(currentNode.left);
            }
            if (currentNode.right != null) {
                q.offer(currentNode.right);
            }
            if (currentNode.value == key) {
                break;
            }
        }
        return q.peek();
    }

    /*
     * zig-zag order traversal
     * remove from back
     * add in front opposite to bfs
     * usage of deque
     */
    public void ZigZagTraversal() {
        List<List<Integer>> result = ZigZagTraversal(root);
        for (List<Integer> level : result) {
            System.out.println(level);
        }
    }

    private List<List<Integer>> ZigZagTraversal(Node node) {
        List<List<Integer>> list = new ArrayList<>();
        if (node == null) {
            return list;
        }

        Deque<Node> deque = new LinkedList<>();
        deque.offer(node);
        boolean reverse = false;

        while (!deque.isEmpty()) {
            int levelSize = deque.size();
            List<Integer> currLevel = new ArrayList<>(levelSize);

            for (int i = 0; i < levelSize; i++) {
                if (!reverse) {
                    Node currentNode = deque.pollFirst();
                    currLevel.add(currentNode.value);
                    if (currentNode.left != null) {
                        deque.offerLast(currentNode.left);
                    }
                    if (currentNode.right != null) {
                        deque.offerLast(currentNode.right);
                    }
                } else {
                    Node currentNode = deque.pollLast();
                    currLevel.add(currentNode.value);
                    if (currentNode.right != null) {
                        deque.offerFirst(currentNode.right);
                    }
                    if (currentNode.left != null) {
                        deque.offerFirst(currentNode.left);
                    }
                }
            }
            list.add(currLevel);
            reverse = !reverse;
        }
        return list;
    }
    /* */

    /* is cousins?? */
    public boolean isCousins(Node root, int x, int y) {
        Node xx = findNode(root, x);
        Node yy = findNode(root, y);
        return ((level(root, xx, 0)) == (level(root, yy, 0)) && (!isSiblings(root, xx, yy)));

    }

    public Node findNode(Node node, int x) {
        if (node == null) {
            return null;
        }
        if (node.value == x) {
            return node;
        }
        Node left = findNode(node.left, x);
        if (left != null) {
            return left;
        }
        return findNode(node.right, x);

    }

    public boolean isSiblings(Node node, Node x, Node y) {
        if (node == null) {
            return false;
        }
        return ((node.left == x && node.right == y) || (node.left == y && node.right == x)
                || isSiblings(node.left, x, y) || isSiblings(node.right, x, y));
    }

    public int level(Node node, Node x, int lev) {
        if (node == null) {
            return 0;
        }
        if (node == x) {
            return lev;

        }
        int l = level(node.left, x, lev + 1);
        if (l != 0) {
            return l;
        }
        return level(node.right, x, lev + 1);
    }

    /* */
    /* Mirror tree */
    public Boolean isMirror(Node node) {
        Queue<Node> queue = new LinkedList<>();
        queue.add(node.left);
        queue.add(node.right);
        while (!queue.isEmpty()) {
            Node left = queue.poll();
            Node right = queue.poll();
            if (left == null && right == null) {
                continue;
            }
            if (left == null || right == null) {
                return false;
            }
            if (left.value != right.value) {
                return false;
            }
            queue.add(left.left);
            queue.add(right.right);
            queue.add(left.right);
            queue.add(right.left);

        }
        return true;
    }

    /* */

    /*
     * Depth First Search: consists of preorder,inorder, postorder
     * inorder- in bst when you want the lowest value
     * postorder- to delete a tree or use root node at last
     * 
     */

    /* */

    public void flatten(Node root){
        if (root==null) {
            return ;
            
        }
        flatten(root.left);
        flatten(root.right);
        if(root.left!=null){
            Node rightTree=root.right;
            root.right=root.left;
            root.left=null;

            Node newrightNode=root.right;
            while(newrightNode.right!=null){
                newrightNode=newrightNode.right;
            }
            newrightNode.right=rightTree;
        }

    }

    /* */
     public Node LeastCommonAncestor(Node root, Node p, Node q){
        if(root==null){
            return null;
        }
        if(root==p || root==q){
            return root;
        }
        Node left=LeastCommonAncestor(root.left,p,q);
        Node right=LeastCommonAncestor(root.right,p,q);
        if(left!=null && right!=null){
            return root;

        }
        return left==null ? right : left;
     }
    /* */
    /*Find all the nodes which are at a distance k from the given target node */
    Map<Node,Integer> map=new HashMap<>();
    public List<Integer> findNodesWithDistanceK(Node node, Node target,int k){
        List<Integer> ans=new ArrayList<>();
        find(node,target);
        search(node,0,k,ans);
        return ans;
    }
    public int find(Node node,Node target){
        if(root==null){
            return -1;
        }
        if(root==target){
            map.put(root, 0);
            return 0;
        }
        int left=find(node.left, target);
        if(left!=-1){
            map.put(node, left+1);
            return left+1;
        }
        int right=find(node.right, target);
        if(right!=-1){
            map.put(node.right, right+1);
            return right+1;
        }

        return -1;

    }
    public void search(Node node,int distance,int k , List<Integer> ans){
        if(root==null){
            return;
        }
        if(map.containsKey(root)){
            distance=map.get(root);
        }
        if(distance==k){
            ans.add(node.value);
            
        }
        search(node.left, distance+1, k, ans);
        search(node.right, distance+1, k, ans);
    }
    /* */

    
    public static void main(String[] args) {
        BST tree = new BST();
        int nums[] = { 5, 2, 7, 1, 4, 6, 9, 8, 3, 10 };
        tree.populate(nums);
        tree.display();

        System.out.println("\nLevel Order Traversal (BFS):");
        tree.BFS();

        System.out.println("\nZigZag Traversal:");
        tree.ZigZagTraversal();
        
        
    }
}
