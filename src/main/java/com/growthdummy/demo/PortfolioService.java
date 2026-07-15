package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PortfolioService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Portfolio> items = new ArrayList<>();
    private long seq = 0;

    public List<Portfolio> findAll() {
        return items;
    }

    public Portfolio create(String name) {
        Portfolio item = new Portfolio(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Portfolio item) {
        System.out.println("created portfolio " + item.getId());
    }
}
