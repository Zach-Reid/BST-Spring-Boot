package com.example.bst.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.bst.model.BstNode;
import com.example.bst.model.TreeRecord;
import com.example.bst.repository.TreeRecordRepository;
import com.example.bst.service.BstService;

@Controller
public class BstController {

    private final BstService bstService;
    private final TreeRecordRepository repository;

    public BstController(BstService bstService, TreeRecordRepository repository) {
        this.bstService = bstService;
        this.repository = repository;
    }

    @GetMapping("/enter-numbers")
    public String enterNumbers() {
        return "enter-numbers";
    }

    @PostMapping("/process-numbers")
    @ResponseBody
    public BstNode processNumbers(@RequestParam String numbers) throws Exception {
        List<Integer> parsed = bstService.parseNumbers(numbers);
        BstNode tree = bstService.buildBalancedTree(parsed);

        // Human-readable tree
        String treePretty = bstService.printTree(tree);

        // Save to database
        repository.save(new TreeRecord(numbers, treePretty));

        return tree;
    }

    @GetMapping("/previous-trees")
    public String previousTrees(Model model) {
        model.addAttribute("trees", repository.findAll());
        return "enter-numbers";
    }
}
