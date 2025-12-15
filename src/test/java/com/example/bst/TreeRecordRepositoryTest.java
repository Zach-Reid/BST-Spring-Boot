package com.example.bst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.bst.model.TreeRecord;
import com.example.bst.repository.TreeRecordRepository;

@SpringBootTest
class TreeRecordRepositoryTest {

    @Autowired
    private TreeRecordRepository repository;

    @Test
    void saveAndRetrieveTreeRecord() {
        TreeRecord record = new TreeRecord("1,2,3", "{}");
        TreeRecord saved = repository.save(record);

        assertNotNull(saved.getId());

        TreeRecord found = repository.findById(saved.getId()).orElseThrow();
        assertEquals("1,2,3", found.getInputNumbers());
    }
}
