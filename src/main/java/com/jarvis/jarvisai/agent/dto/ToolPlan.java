package com.jarvis.jarvisai.agent.dto;

import java.util.List;

public class ToolPlan {

    private List<String> tools;

    public ToolPlan() {
    }

    public ToolPlan(List<String> tools) {
        this.tools = tools;
    }

    public List<String> getTools() {
        return tools;
    }

    public void setTools(List<String> tools) {
        this.tools = tools;
    }
}