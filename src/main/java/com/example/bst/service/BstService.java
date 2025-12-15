package com.example.bst.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bst.model.BstNode;

@Service
public class BstService {

    /** Parse a comma-separated string into a list of integers */
    public List<Integer> parseNumbers(String input) {
        List<Integer> nums = new ArrayList<>();
        for (String s : input.split(",")) {
            nums.add(Integer.valueOf(s.trim()));
        }
        return nums;
    }

    /** Build a balanced BST from a list of numbers */
    public BstNode buildBalancedTree(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers); // defensive copy
        Collections.sort(copy);
        return build(copy, 0, copy.size() - 1);
    }

    private BstNode build(List<Integer> nums, int left, int right) {
        if (left > right) return null;
        int mid = (left + right) / 2;
        BstNode node = new BstNode(nums.get(mid));
        node.setLeft(build(nums, left, mid - 1));
        node.setRight(build(nums, mid + 1, right));
        return node;
    }

    /** Human-readable tree output */
    public String printTree(BstNode root) {
        StringBuilder sb = new StringBuilder();
        printNode(root, sb, 0);
        return sb.toString();
    }

    private void printNode(BstNode node, StringBuilder sb, int depth) {
        if (node == null) return;
        printNode(node.getRight(), sb, depth + 1);
        sb.append("    ".repeat(depth)).append(node.getValue()).append("\n");
        printNode(node.getLeft(), sb, depth + 1);
    }
}
