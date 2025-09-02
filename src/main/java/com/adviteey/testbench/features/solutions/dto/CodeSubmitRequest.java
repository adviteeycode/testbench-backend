package com.adviteey.testbench.features.solutions.dto;

import lombok.Data;

import com.fasterxml.jackson.databind.ObjectMapper;

@Data
public class CodeSubmitRequest {
    private Integer question_id;
    private Integer language_id;
    private String source_code;

    private String testHarness;

    public String getFinalCode(String input, String output, String methodName) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            String testHarness = """
                    import java.util.*;
                    import java.util.function.Function;

                    // [[USER_CODE]]

                    class TestRunner {
                        public static <T, R> void runTests(List<T> inputs, List<R> expectedOutputs, Function<T, R> functionUnderTest) {
                            int passed = 0;

                            StringBuilder resultBuilder = new StringBuilder();
                            resultBuilder.append("============== Test Results ==============").append("\\n");

                            for (int i = 0; i < inputs.size(); i++) {
                                resultBuilder.append("Test Case ").append(i + 1).append(":");

                                try {
                                    R actual = functionUnderTest.apply(inputs.get(i));
                                    R expected = expectedOutputs.get(i);


                                    if (Objects.equals(actual, expected)) {
                                        resultBuilder.append(" Passed").append("\\n");
                                        passed++;
                                        } else {
                                            resultBuilder.append(" Failed").append("\\n");
                                            resultBuilder.append("  Input:    ").append(inputs.get(i)).append("\\n");
                                            resultBuilder.append("  Expected: ").append(expected).append("\\n");
                                            resultBuilder.append("  Output:   ").append(actual).append("\\n");
                                            }
                                            } catch (Exception e) {
                                                resultBuilder.append("  Input:    ").append(inputs.get(i)).append("\\n");
                                    resultBuilder.append("  Output:   Exception occurred").append("\\n");
                                    resultBuilder.append("  Message:  ").append(e.getClass().getSimpleName())
                                                 .append(": ").append(e.getMessage()).append("\\n");
                                    resultBuilder.append("  Result:   Crashed").append("\\n");
                                }

                                resultBuilder.append("------------------------------------------").append("\\n");
                            }

                            resultBuilder.append("Summary: ").append(passed).append(" / ").append(inputs.size()).append(" test cases passed.");

                            System.out.print(resultBuilder.toString());
                        }
                    }

                    public class Main {
                        public static void main(String[] args) {
                            // [[USER_INPUTS]]
                            // [[EXPECTED_OUTPUTS]]

                            Solution solution = new Solution();
                            TestRunner.runTests(inputs, expected, solution::[[METHOD_NAME]]);
                        }
                    }
                    """;

            String finalCode = testHarness.replace("// [[USER_CODE]]", source_code);
            // Replace other placeholders with some default or dynamically filled values if
            // needed
            finalCode = finalCode.replace("// [[USER_INPUTS]]", input);
            finalCode = finalCode.replace("// [[EXPECTED_OUTPUTS]]", output);
            finalCode = finalCode.replace("[[METHOD_NAME]]", methodName); // Assuming the method name is 'solve'

            return String.format("""
                    {
                        "language_id": %d,
                        "source_code": %s
                    }
                    """, language_id, objectMapper.writeValueAsString(finalCode));

        } catch (Exception e) {
            throw e;
        }
    }

}
