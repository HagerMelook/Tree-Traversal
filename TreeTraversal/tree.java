package TreeTraversal;
import java.util.ArrayList;
import java.util.HashMap;

public class tree {
    HashMap <Integer,ArrayList<Integer>> tree = new HashMap<>();
    ArrayList<Integer> traversal = new ArrayList<>();
    public void addNode(int value,int left, int right){
        ArrayList<Integer> descendents = new ArrayList<>();
        descendents.add(left);
        descendents.add(right);
        tree.put(value, descendents);
    }

    public void preorderTraversal(int start){
        if(start == -1)
            return;
        ArrayList<Integer> descendents = tree.get(start);
        traversal.add(start);
        preorderTraversal(descendents.get(0));
        preorderTraversal(descendents.get(1));
    }

    public void postorderTraversal(int start){
        if(start == -1)
            return;
        ArrayList<Integer> descendents = tree.get(start);
        postorderTraversal(descendents.get(0));
        postorderTraversal(descendents.get(1));
        traversal.add(start);
    }

    public void inorderTraversal(int start){
        if(start == -1)
            return;
        ArrayList<Integer> descendents = tree.get(start);
        inorderTraversal(descendents.get(0));
        traversal.add(start);
        inorderTraversal(descendents.get(1));
    }
}
