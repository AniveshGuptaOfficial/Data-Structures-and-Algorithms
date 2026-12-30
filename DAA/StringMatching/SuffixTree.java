import java.util.HashMap;
import java.util.Map;

public class SuffixTree {
    // Ukkonen's linear-time O(n) Suffix Tree construction
    static class Node {
        Map<Character, Node> children = new HashMap<>();
        int start;
        End end;
        Node suffixLink;
        int suffixIndex = -1;

        Node(int start, End end) {
            this.start = start;
            this.end = end;
        }

        int edgeLength() {
            return end.value - start + 1;
        }
    }

    static class End {
        int value;

        End(int value) {
            this.value = value;
        }
    }

    private final String text;
    private final Node root;
    private final End leafEnd = new End(-1);
    private Node activeNode;
    private int activeEdge = -1;
    private int activeLength = 0;
    private int remainingSuffixCount = 0;
    private Node lastNewNode = null;

    public SuffixTree(String rawText) {
        this.text = rawText.endsWith("$") ? rawText : rawText + "$";
        this.root = new Node(-1, new End(-1));
        this.activeNode = root;
        build();
        setSuffixIndices(root, 0);
    }

    private void build() {
        for (int i = 0; i < text.length(); i++) {
            extendSuffixTree(i);
        }
    }

    private boolean walkDown(Node currNode) {
        int len = currNode.edgeLength();
        if (activeLength >= len) {
            activeEdge += len;
            activeLength -= len;
            activeNode = currNode;
            return true;
        }
        return false;
    }

    private void extendSuffixTree(int pos) {
        leafEnd.value = pos;
        remainingSuffixCount++;
        lastNewNode = null;

        while (remainingSuffixCount > 0) {
            if (activeLength == 0) {
                activeEdge = pos;
            }
            char edgeChar = text.charAt(activeEdge);
            if (!activeNode.children.containsKey(edgeChar)) {
                activeNode.children.put(edgeChar, new Node(pos, leafEnd));
                if (lastNewNode != null) {
                    lastNewNode.suffixLink = activeNode;
                    lastNewNode = null;
                }
            } else {
                Node next = activeNode.children.get(edgeChar);
                if (walkDown(next)) {
                    continue;
                }
                if (text.charAt(next.start + activeLength) == text.charAt(pos)) {
                    if (lastNewNode != null && activeNode != root) {
                        lastNewNode.suffixLink = activeNode;
                        lastNewNode = null;
                    }
                    activeLength++;
                    break;
                }
                End splitEnd = new End(next.start + activeLength - 1);
                Node split = new Node(next.start, splitEnd);
                activeNode.children.put(edgeChar, split);
                split.children.put(text.charAt(pos), new Node(pos, leafEnd));
                next.start += activeLength;
                split.children.put(text.charAt(next.start), next);

                if (lastNewNode != null) {
                    lastNewNode.suffixLink = split;
                }
                lastNewNode = split;
            }

            remainingSuffixCount--;
            if (activeNode == root && activeLength > 0) {
                activeLength--;
                activeEdge = pos - remainingSuffixCount + 1;
            } else if (activeNode != root) {
                activeNode = (activeNode.suffixLink != null) ? activeNode.suffixLink : root;
            }
        }
    }

    private void setSuffixIndices(Node node, int labelHeight) {
        if (node == null) {
            return;
        }
        boolean isLeaf = true;
        for (Node child : node.children.values()) {
            isLeaf = false;
            setSuffixIndices(child, labelHeight + child.edgeLength());
        }
        if (isLeaf) {
            node.suffixIndex = text.length() - labelHeight;
        }
    }

    public boolean contains(String pattern) {
        if (pattern.isEmpty()) {
            return true;
        }
        Node curr = root;
        int idx = 0;
        while (idx < pattern.length()) {
            char ch = pattern.charAt(idx);
            Node next = curr.children.get(ch);
            if (next == null) {
                return false;
            }
            for (int k = next.start; k <= next.end.value && idx < pattern.length(); k++, idx++) {
                if (text.charAt(k) != pattern.charAt(idx)) {
                    return false;
                }
            }
            curr = next;
        }
        return true;
    }

    public void printTree() {
        System.out.println("Suffix Tree edges for \"" + text + "\":");
        printEdges(root, 0);
    }

    private void printEdges(Node node, int depth) {
        for (Node child : node.children.values()) {
            String label = text.substring(child.start, child.end.value + 1);
            System.out.print("  ".repeat(depth) + "|- \"" + label + "\"");
            if (child.suffixIndex >= 0) {
                System.out.println(" [suffix " + child.suffixIndex + "]");
            } else {
                System.out.println();
                printEdges(child, depth + 1);
            }
        }
    }

    public static void main(String[] args) {
        String text = "banana";
        SuffixTree tree = new SuffixTree(text);
        tree.printTree();

        System.out.println("\nSubstring queries:");
        String[] queries = { "ana", "ban", "nana", "apple" };
        for (String q : queries) {
            System.out.println("  contains(\"" + q + "\") = " + tree.contains(q));
        }
    }
}
