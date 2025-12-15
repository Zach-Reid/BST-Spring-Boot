package com.example.bst;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.example.bst.model.BstNode;
import com.example.bst.service.BstService;

class BstServiceTest {

    private final BstService service = new BstService();

    @Test
    void buildBalancedTree_placesMedianAtRoot() {
        // List.of() is immutable — make it mutable
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5));

        BstNode root = service.buildBalancedTree(nums);

        assertEquals(3, root.getValue());
    }

    @Test
    void parseNumbers_parsesCommaSeparatedValues() {
        List<Integer> nums = service.parseNumbers("5, 3, 7");
        assertEquals(List.of(5, 3, 7), nums);
    }
}
