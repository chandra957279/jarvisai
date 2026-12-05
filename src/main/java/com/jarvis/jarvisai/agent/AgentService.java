package com.jarvis.jarvisai.agent;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.agent.executor.ToolExecutor;
import com.jarvis.jarvisai.agent.planner.AgentPlanner;

@Service
public class AgentService {

    private final AgentPlanner planner;
    private final ToolExecutor executor;

    public AgentService(AgentPlanner planner,
                        ToolExecutor executor) {

        this.planner = planner;
        this.executor = executor;
    }

    public String process(String question) {

    	List<String> tools = planner.decideTool(question);

    	return executor.execute(tools, question);
    }
}