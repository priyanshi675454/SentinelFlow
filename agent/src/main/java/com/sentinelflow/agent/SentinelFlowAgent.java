package com.sentinelflow.agent;

import java.lang.instrument.Instrumentation;

public class SentinelFlowAgent {
    public static void premain(String agentArgs, Instrumentation inst) {
        System.out.println("SentinelFlow Agent loaded");
        // TODO: Add transformers for method interception
    }

    public static void agentmain(String agentArgs, Instrumentation inst) {
        premain(agentArgs, inst);
    }
}