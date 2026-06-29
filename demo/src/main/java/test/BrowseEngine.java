package test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BrowseEngine {

    public BrowseResult evaluate(
            BrowseRequest request,
            List<Product> products,
            Set<String> includedCategories) {

        int limit = request.maxResults;

        // BUG 2: wrong condition for default limit
        if (limit < 0) { limit = 0; }

        List<Product> eligible = new ArrayList<>();
        for (Product product : products) {
            // BUG 3: logic is inverted + missing region filter
            if (includedCategories.contains(product.categoryId)) {
                continue;
            }
            eligible.add(product);
        }

        eligible.sort((a, b) -> {
            if (b.popularityScore != a.popularityScore)
                return b.popularityScore - a.popularityScore;
            return a.productId.compareTo(b.productId);
        });

        BrowseResult result = new BrowseResult();
        result.queryId = request.queryId;
        result.matchedCount = eligible.size();
        result.products = eligible.subList(0, Math.min(limit, eligible.size()));
        return result;
    }
}