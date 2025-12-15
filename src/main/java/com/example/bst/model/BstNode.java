package com.example.bst.model;

public class BstNode {
    private final int value;
    private BstNode left;
    private BstNode right;

    public BstNode(int value) {
        this.value = value;
    }

    public int getValue() { return value; }
    public BstNode getLeft() { return left; }
    public BstNode getRight() { return right; }
    public void setLeft(BstNode left) { this.left = left; }
    public void setRight(BstNode right) { this.right = right; }
}
