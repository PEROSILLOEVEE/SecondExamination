/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package perosillo_secondexamination;

import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class UniqueWordsApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            sb.append(line).append(' ');
            if (line.contains(".")) break;
        }
        sc.close();

        String[] tokens = sb.toString().split("[^A-Za-z]+");
        Set<String> seen = new HashSet<>();
        BinarySearchTree tree = new BinarySearchTree();

        for (String w : tokens) {
            if (w.isEmpty()) continue;
            String lw = w.toLowerCase();
            if (seen.add(lw)) {
                tree.insert(lw, w);
            }
        }

        System.out.println("Inorder:");
        tree.inorder();
        System.out.println("\nPreorder:");
        tree.preorder();
        System.out.println("\nPostorder:");
        tree.postorder();
    }
}