package TreeTraversal;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class treeRep {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("\nEnter the value of the root node: ");
        int start = reader.nextInt();
        tree tree = new tree();
        Queue <Integer> traversal = new LinkedList<>();
        traversal.add(start);
        while(!traversal.isEmpty()){
            int value = traversal.remove();
            System.out.println("Enter left child value of "+ value+" (or -1 to skip):");
            int left = reader.nextInt();
            System.out.println("Enter right child value of "+ value+" (or -1 to skip):");
            int right = reader.nextInt();
            if(left!=-1)
                traversal.add(left);
            if(right!=-1)
                traversal.add(right);
            tree.addNode(value, left, right);
        }
        tree.preorderTraversal(start);
        System.out.print("\nPreorder Traversal: ");
        for(int i = 0; i<tree.traversal.size();i++)
            System.out.print(tree.traversal.get(i)+" ");
        tree.traversal = new ArrayList<>();

        tree.inorderTraversal(start);
        System.out.print("\nInorder Traversal: ");
        for(int i = 0; i<tree.traversal.size();i++)
            System.out.print(tree.traversal.get(i)+" ");
        tree.traversal = new ArrayList<>();

        tree.postorderTraversal(start);
        System.out.print("\nPostorder Traversal: ");
        for(int i = 0; i<tree.traversal.size();i++)
            System.out.print(tree.traversal.get(i)+" ");
        reader.close();
    }
}
