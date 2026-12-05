package com.jarvis.jarvisai.agent.dto;

public class ToolDecision {

    private String tool;

    public ToolDecision() {
    }

    public ToolDecision(String tool) {
        this.tool = tool;
    }

    public String getTool() {
        return tool;
    }

    public void setTool(String tool) {
        this.tool = tool;
    }
}