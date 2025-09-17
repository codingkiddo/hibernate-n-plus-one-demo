package com.codingkiddo.hnplus1;

import com.codingkiddo.hnplus1.service.DemoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class NPlusOneDemoTests {

    @Autowired
    DemoService demo;

    @Test
    void baselineShowsNPlusOne() {
        long before = demo.getPreparedStatementsCount();
        int total = demo.baselineNPlusOne();
        long after = demo.getPreparedStatementsCount();
        long delta = after - before;
        // 5 authors -> expect >= 6 statements (1 for authors + >=5 for collections), allow cushion
        assertTrue(delta >= 6, "Expected N+1-ish behavior (>=6 statements), but got " + delta + " and totalBooks=" + total);
    }

    @Test
    void joinFetchFixUsesSingleQuery() {
        long before = demo.getPreparedStatementsCount();
        int total = demo.joinFetchFix();
        long after = demo.getPreparedStatementsCount();
        long delta = after - before;
        assertTrue(delta <= 2, "JOIN FETCH should be ~1 query, got " + delta + " and totalBooks=" + total);
    }

    @Test
    void entityGraphFixUsesSingleQuery() {
        long before = demo.getPreparedStatementsCount();
        int total = demo.entityGraphFix();
        long after = demo.getPreparedStatementsCount();
        long delta = after - before;
        assertTrue(delta <= 2, "EntityGraph should be ~1 query, got " + delta + " and totalBooks=" + total);
    }
}
