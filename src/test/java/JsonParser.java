import com.google.gson.JsonElement;

public class JsonParser {

    public static void main(String[] args) {
        String json = "{\"id\":987654321,\"user\":{\"name\":\"Alex\",\"active\":true,\"roles\":[\"admin\",\"editor\"],\"profile\":{\"age\":29,\"address\":{\"street\":\"42 Main St\",\"city\":\"Bucharest\",\"coordinates\":{\"lat\":44.4268,\"lon\":26.1025}}}},"
                + "\"items\":[{\"id\":1,\"tags\":[\"a\",\"b\"],\"meta\":{\"x\":null,\"y\":[1,2,{\"z\":\"escaped \\\"quote\\\"\"}]}},"
                + "{\"id\":2,\"tags\":[],\"meta\":{\"x\":false,\"y\":{\"nested\":[[1,2],[3,{\"deep\":{\"value\":\"hello world\"}}]]}}}],"
                + "\"matrix\":[[1,2,3],[4,5,[6,7]],[]],"
                + "\"unicode\":\"こんにちは 🌍 \\u00E9\","
                + "\"escaped\":\"line1\\nline2\\t\\\"quoted\\\"\\\\path\","
                + "\"numbers\":[0,-1,3.141592653589793,1e10,-2.5E-4],"
                + "\"nullable\":null,\"emptyObject\":{},\"emptyArray\":[],"
                + "\"flags\":[true,false,true],"
                + "\"deep\":{\"a\":{\"b\":{\"c\":{\"d\":{\"e\":[{\"f\":1},{\"f\":2},{\"f\":{\"g\":[null,{\"h\":\"end\"}]}}]}}}}}}";

        com.google.gson.JsonParser parser = new com.google.gson.JsonParser();

        int warmup = 10_000;
        int iterations = 100_000;

        for (int i = 0; i < warmup; i++) {
            parser.parse(json);
        }

        long start = System.nanoTime();

        for (int i = 0; i < iterations; i++) {
            JsonElement result = parser.parse(json);
        }

        long elapsed = System.nanoTime() - start;

        System.out.printf("Total: %.3f ms%n", elapsed / 1_000_000.0);
        System.out.printf("Average: %.3f µs/op%n",
                elapsed / (double) iterations / 1_000.0);
        System.out.printf("Throughput: %.0f ops/sec%n",
                iterations * 1_000_000_000.0 / elapsed);

        System.out.println(parser.parse(json));
    }

}
