import java.util.Scanner;

public class HuffmanEncoding {
    static final int MAX_SIZE = 256;

    static class Node {
        char character;
        int frequency;
        Node left;
        Node right;

        Node(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
        }
    }

    static class MinHeap {
        int size;
        Node[] array = new Node[MAX_SIZE];
    }

    static void swapNodes(MinHeap heap, int i, int j) {
        Node temp = heap.array[i];
        heap.array[i] = heap.array[j];
        heap.array[j] = temp;
    }

    static void heapify(MinHeap heap, int idx) {
        int smallest = idx;
        int left = 2 * idx + 1;
        int right = 2 * idx + 2;

        if (left < heap.size && heap.array[left].frequency < heap.array[smallest].frequency) {
            smallest = left;
        }
        if (right < heap.size && heap.array[right].frequency < heap.array[smallest].frequency) {
            smallest = right;
        }
        if (smallest != idx) {
            swapNodes(heap, smallest, idx);
            heapify(heap, smallest);
        }
    }

    static void insertMinHeap(MinHeap heap, Node node) {
        heap.size++;
        int i = heap.size - 1;
        while (i > 0 && node.frequency < heap.array[(i - 1) / 2].frequency) {
            heap.array[i] = heap.array[(i - 1) / 2];
            i = (i - 1) / 2;
        }
        heap.array[i] = node;
    }

    static Node extractMin(MinHeap heap) {
        Node temp = heap.array[0];
        heap.array[0] = heap.array[heap.size - 1];
        heap.size--;
        heapify(heap, 0);
        return temp;
    }

    static MinHeap buildMinHeap(char[] data, int[] freq, int size) {
        MinHeap heap = new MinHeap();
        for (int i = 0; i < size; i++) {
            heap.array[i] = new Node(data[i], freq[i]);
        }
        heap.size = size;
        for (int i = (size - 1) / 2; i >= 0; i--) {
            heapify(heap, i);
        }
        return heap;
    }

    static Node buildHuffmanTree(char[] data, int[] freq, int size) {
        if (size == 0) {
            return null;
        }
        MinHeap heap = buildMinHeap(data, freq, size);
        while (heap.size != 1) {
            Node left = extractMin(heap);
            Node right = extractMin(heap);
            Node top = new Node('$', left.frequency + right.frequency);
            top.left = left;
            top.right = right;
            insertMinHeap(heap, top);
        }
        return extractMin(heap);
    }

    static void generateHuffmanCodes(Node root, String code, String[] codes) {
        if (root == null) {
            return;
        }
        if (root.left != null) {
            generateHuffmanCodes(root.left, code + "0", codes);
        }
        if (root.right != null) {
            generateHuffmanCodes(root.right, code + "1", codes);
        }
        if (root.left == null && root.right == null) {
            String finalCode = code.isEmpty() ? "0" : code;
            codes[root.character & 0xFF] = finalCode;
            System.out.println(root.character + ": " + finalCode);
        }
    }

    static int countFrequency(String message, char[] characters, int[] frequencies) {
        int[] count = new int[MAX_SIZE];
        for (int i = 0; i < message.length(); i++) {
            count[message.charAt(i) & 0xFF]++;
        }
        int size = 0;
        for (int i = 0; i < MAX_SIZE; i++) {
            if (count[i] > 0) {
                characters[size] = (char) i;
                frequencies[size] = count[i];
                size++;
            }
        }
        return size;
    }

    static void encodeMessage(String message, String[] codes) {
        System.out.print("\nEncoded Message: ");
        for (int i = 0; i < message.length(); i++) {
            String code = codes[message.charAt(i) & 0xFF];
            if (code != null) {
                System.out.print(code);
            }
        }
        System.out.println();
    }

    static void decodeMessage(String encoded, Node root) {
        System.out.print("\nDecoded Message: ");
        if (root.left == null && root.right == null) {
            for (int i = 0; i < encoded.length(); i++) {
                System.out.print(root.character);
            }
            System.out.println();
            return;
        }
        Node current = root;
        for (int i = 0; i < encoded.length(); i++) {
            current = (encoded.charAt(i) == '0') ? current.left : current.right;
            if (current.left == null && current.right == null) {
                System.out.print(current.character);
                current = root;
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[] characters = new char[MAX_SIZE];
        int[] frequencies = new int[MAX_SIZE];
        String[] codes = new String[MAX_SIZE];
        Node root = null;
        int choice;

        do {
            System.out.println("\nHuffman Encoding Menu");
            System.out.println("1. Input message and generate Huffman codes");
            System.out.println("2. Encode a message");
            System.out.println("3. Decode a message");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter the message: ");
                    String message = scanner.nextLine();
                    int size = countFrequency(message, characters, frequencies);
                    System.out.println("\nCharacter Frequencies:");
                    for (int i = 0; i < size; i++) {
                        System.out.println(characters[i] + ": " + frequencies[i]);
                    }
                    codes = new String[MAX_SIZE];
                    root = buildHuffmanTree(characters, frequencies, size);
                    System.out.println("\nHuffman Codes:");
                    generateHuffmanCodes(root, "", codes);
                    break;
                case 2:
                    if (root == null) {
                        System.out.println("\nHuffman Tree not generated yet. Please generate it first.");
                        break;
                    }
                    System.out.print("\nEnter the message to encode: ");
                    encodeMessage(scanner.nextLine(), codes);
                    break;
                case 3:
                    if (root == null) {
                        System.out.println("\nHuffman Tree not generated yet. Please generate it first.");
                        break;
                    }
                    System.out.print("\nEnter the encoded message to decode: ");
                    decodeMessage(scanner.nextLine(), root);
                    break;
                case 4:
                    System.out.println("\nExiting the program.");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
                    break;
            }
        } while (choice != 4);

        scanner.close();
    }
}
