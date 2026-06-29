package test;

import java.util.Map;

public class ProductParser {

    public Product parse(Map<String, Object> json) {
        Product p = new Product();

        for (Map.Entry<String, Object> entry : json.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue().toString();

            // BUG 4: productId and name are swapped
            if (key.equals("product_id")) {
                p.name = value;
            } else if (key.equals("name")) {
                p.productId = value;
            }

            // BUG 5: popularity_score is never parsed
            else if (key.equals("category_id")) {
                p.categoryId = value;
            } else if (key.equals("region")) {
                p.region = value;
            } else if (key.equals("popularity_score")) {
                // missing
            }
        }
        return p;
    }
}