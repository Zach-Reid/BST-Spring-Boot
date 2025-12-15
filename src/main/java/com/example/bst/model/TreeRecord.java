package com.example.bst.model;

import jakarta.persistence.*;

@Entity
public class TreeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 500)
    private String inputNumbers;

    @Lob
    private String treeJson;

    public TreeRecord() {}
    public TreeRecord(String inputNumbers, String treeJson) {
        this.inputNumbers = inputNumbers;
        this.treeJson = treeJson;
    }

    public Long getId() { return id; }
    public String getInputNumbers() { return inputNumbers; }
    public String getTreeJson() { return treeJson; }
}
