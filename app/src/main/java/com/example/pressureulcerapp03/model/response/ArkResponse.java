package com.example.pressureulcerapp03.model.response;

import java.util.List;

public class ArkResponse {
    // 基础字段
    private long created_at;
    private String id;
    private int max_output_tokens;
    private String model;
    private String object;
    private String service_tier;
    private String status;
    private boolean store;
    private long expire_at;

    // 核心输出字段（包含识别结果）
    private List<Output> output;

    // 用量统计
    private Usage usage;

    // ---------------------- Getter 方法 ----------------------
    public long getCreated_at() { return created_at; }
    public String getId() { return id; }
    public int getMax_output_tokens() { return max_output_tokens; }
    public String getModel() { return model; }
    public String getObject() { return object; }
    public String getService_tier() { return service_tier; }
    public String getStatus() { return status; }
    public boolean isStore() { return store; }
    public long getExpire_at() { return expire_at; }
    public List<Output> getOutput() { return output; }
    public Usage getUsage() { return usage; }

    // ---------------------- 内部类：Output ----------------------
    public static class Output {
        private String id;
        private String type;
        private String role;
        private String status;
        private List<Content> content;
        private List<Summary> summary;

        public String getId() { return id; }
        public String getType() { return type; }
        public String getRole() { return role; }
        public String getStatus() { return status; }
        public List<Content> getContent() { return content; }
        public List<Summary> getSummary() { return summary; }
    }

    // ---------------------- 内部类：Content（最终识别结果在这里） ----------------------
    public static class Content {
        private String type;
        private String text;

        public String getType() { return type; }
        public String getText() { return text; }
    }

    // ---------------------- 内部类：Summary ----------------------
    public static class Summary {
        private String type;
        private String text;

        public String getType() { return type; }
        public String getText() { return text; }
    }

    // ---------------------- 内部类：Usage ----------------------
    public static class Usage {
        private int input_tokens;
        private int output_tokens;
        private int total_tokens;
        private InputTokensDetails input_tokens_details;
        private OutputTokensDetails output_tokens_details;

        public int getInput_tokens() { return input_tokens; }
        public int getOutput_tokens() { return output_tokens; }
        public int getTotal_tokens() { return total_tokens; }
        public InputTokensDetails getInput_tokens_details() { return input_tokens_details; }
        public OutputTokensDetails getOutput_tokens_details() { return output_tokens_details; }

        public static class InputTokensDetails {
            private int cached_tokens;
            public int getCached_tokens() { return cached_tokens; }
        }

        public static class OutputTokensDetails {
            private int reasoning_tokens;
            public int getReasoning_tokens() { return reasoning_tokens; }
        }
    }
}
/*public class ArkResponse {
    // 与当前 JSON 完全匹配的字段
    private long created;
    private String id;
    private String model;
    private String object;
    private Usage usage;

    // 预留：模型生成识别结果后会出现的字段
    private List<Choice> choices;

    // ---------------------- Getter 方法 ----------------------
    public long getCreated() {
        return created;
    }

    public String getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public String getObject() {
        return object;
    }

    public Usage getUsage() {
        return usage;
    }

    public List<Choice> getChoices() {
        return choices;
    }

    // ---------------------- 内部类：Usage ----------------------
    public static class Usage {
        private int completion_tokens;
        private int prompt_tokens;
        private int total_tokens;

        public int getCompletion_tokens() {
            return completion_tokens;
        }

        public int getPrompt_tokens() {
            return prompt_tokens;
        }

        public int getTotal_tokens() {
            return total_tokens;
        }
    }

    // ---------------------- 内部类：Choice（模型输出时才会有值） ----------------------
    public static class Choice {
        private Message message;

        public Message getMessage() {
            return message;
        }
    }

    // ---------------------- 内部类：Message ----------------------
    public static class Message {
        private String content;

        public String getContent() {
            return content;
        }
    }
}

 */


/*public class ArkResponse {
    private List<Choice> choices;

    public List<Choice> getChoices() {
        return choices;
    }

    public static class Choice {
        private Message message;

        public Message getMessage() {
            return message;
        }
    }

    public static class Message {
        private String content;

        public String getContent() {
            return content;
        }
    }
}

 */


