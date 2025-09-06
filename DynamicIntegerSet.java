import java.util.ArrayList;
import java.util.List;

public class DynamicIntegerSet implements DynamicSet {
    public static class Node implements PrintableNode {
        Integer data;
        Node left, right;
        Node(int x) { this(x, null, null); }
        Node(int x, Node left, Node right) {
        this.data = x;
        this.left = left;
        this.right = right;
    }
    @Override
    public String getValueAsString() { return data.toString(); }
    @Override
    public PrintableNode getLeft() { return left; }
    @Override
    public PrintableNode getRight() { return right; }
    }
    Node root;
    public DynamicIntegerSet(Integer x){
        root=new Node(x);
    }
    // this method must be there exactly in this form
    public Node root() { return this.root; }
    /**
    * @return the number of elements in this set
    */
    public int size(){
        return size(this.root);
    }
    private int size(Node next){
        Node it=next;
        int accumulate=0;
        if(it.data!=null)
            accumulate++;
        if(it.left!=null)
            accumulate+=size(it.left);
        if(it.right!=null)
            accumulate+=size(it.right);
        return accumulate;
    }
    /**
    * Checks if a specified element is a member of this set.
    *
    * @param x the specified element to be checked for set membership
    * @return <code>true</code> if and only if this set contains the specified element
    */
    public boolean contains(Integer x){
        Node curr = this.root;
        while (curr != null) {
            if (x < curr.data) {
                curr = (Node)curr.getLeft();
            } else if (x > curr.data) {
                curr = (Node)curr.getRight();
            } else {
                return true;
            }
        }
        return false;
    }
    /**
    * Adds a specified element to this set. Addition is successful unless the set already contains
    * this element.
    *
    * @param x the specified element to be added to this set
    * @return <code>true</code> if and only if the specified element was successfully added
    */
    public boolean add(Integer x){
        // find where to put x
        Node curr = this.root;
        while (curr != null) {
            if (x < curr.data) {
                if (curr.getLeft() == null) {
                    curr.left = new Node(x);
                    return true;
                }
                curr = (Node)curr.getLeft();
            } else if (x > curr.data) {
                if (curr.getRight() == null) {
                    curr.right = new Node(x);
                    return true;
                }
                curr = (Node)curr.getRight();
            } else {
                return false;
            }
        }
        return false;

        
    }
    /**
    * Removes a specified element from this set.
    *
    * @param x the specified element to be removed from this set
    * @return <code>true</code> if and only if this element was successfully removed
    */
    public boolean remove(Integer x){
        Node parent = null;
        Node curr = this.root;
        while (curr != null) {
            if (x < curr.data) {
                parent = curr;
                curr = (Node)curr.getLeft();
            } else if (x > curr.data) {
                parent = curr;
                curr = (Node)curr.getRight();
            } else {
                break;
            }
        }
        if (curr == null) {
            return false;
        }
        // Case 1: leaf node
        if (size(curr) == 1) {
            if (parent.getLeft() == curr) {
                parent.left = null;
            } else {
                parent.right = null;
            }
        }
        // Case 2: node has one child
        else if (curr.getLeft() == null ^ curr.getRight() == null) {
            Node lc = (Node)curr.getLeft();
            Node rc = (Node)curr.getRight();
            if (parent.getLeft() == curr) {
                parent.left = lc != null ? lc : rc;
            } else {
                parent.right = lc != null ? lc : rc;
            }
        }
        // Case 3: node has two children
        else {
            Node succNode = (Node)curr.getRight();
            while (succNode != null) {
                if (succNode.getLeft() == null) {
                    if (succNode.getRight() != null) {
                        succNode = (Node)succNode.getRight();
                    } else {
                        break;
                    }
                } else {
                    succNode = (Node)succNode.getLeft();
                }
            }
            // succ node found
            remove(succNode.data);
            if (parent.getLeft() == curr) {
                parent.left.data = succNode.data;
            } else {
                parent.right.data = succNode.data;
            }
        }
        return true;
        
    }
public static void printTree(PrintableNode node) {
    List<List<String>>  lines = new ArrayList<>();
    List<PrintableNode> level = new ArrayList<>();
    List<PrintableNode> next  = new ArrayList<>();

    level.add(node);
    int nn = 1;
    int widest = 0;
    while (nn != 0) {
        List<String> line = new ArrayList<>();
        nn = 0;
        for (PrintableNode n : level) {
            if (n == null) {
                line.add(null);
                next.add(null);
                next.add(null);
            } else {
                String aa = n.getValueAsString();
                line.add(aa);
                if (aa.length() > widest)
                    widest = aa.length();
                next.add(n.getLeft());
                next.add(n.getRight());
                if (n.getLeft() != null)
                    nn++;
                if (n.getRight() != null)
                    nn++;
            }
        }
        if (widest%2 == 1)
            widest++;
        lines.add(line);
        List<PrintableNode> tmp = level;
        level = next;
        next = tmp;
        next.clear();
    }

    int perpiece = lines.get(lines.size() - 1).size() * (widest + 4);
    for (int i = 0; i < lines.size(); i++) {
        List<String> line = lines.get(i);
        int hpw = (int) Math.floor(perpiece / 2f) - 1;

        if (i > 0) {
            for (int j = 0; j < line.size(); j++) {

                // split node
                char c = ' ';
                if (j % 2 == 1) {
                    if (line.get(j - 1) != null) {
                        c = (line.get(j) != null) ? '┴' : '┘';
                    } else {
                        if (j < line.size() && line.get(j) != null) c = '└';
                    }
                }
                System.out.print(c);

                // lines and spaces
                if (line.get(j) == null) {
                    for (int k = 0; k < perpiece - 1; k++) {
                        System.out.print(" ");
                    }
                } else {
                    for (int k = 0; k < hpw; k++) {
                        System.out.print(j % 2 == 0 ? " " : "─");
                    }
                    System.out.print(j % 2 == 0 ? "┌" : "┐");
                    for (int k = 0; k < hpw; k++) {
                        System.out.print(j % 2 == 0 ? "─" : " ");
                    }
                }
            }
            System.out.println();
        }

        // print line of numbers
        for (String f : line) {
            if (f == null) f = "";
            final float a    = perpiece / 2f - f.length() / 2f;
            int   gap1 = (int) Math.ceil(a);
            int   gap2 = (int) Math.floor(a);

            // a number
            for (int k = 0; k < gap1; k++) {
                System.out.print(" ");
            }
            System.out.print(f);
            for (int k = 0; k < gap2; k++) {
                System.out.print(" ");
            }
        }
        System.out.println();
         perpiece /= 2;
    }
} 
}
// rest of your code for this class, including the size, contains, add, and remove methods