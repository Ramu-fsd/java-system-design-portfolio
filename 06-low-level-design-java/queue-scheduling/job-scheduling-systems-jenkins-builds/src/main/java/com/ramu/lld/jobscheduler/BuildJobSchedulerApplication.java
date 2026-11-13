package com.ramu.lld.jobscheduler;

public final class BuildJobSchedulerApplication {
    private BuildJobSchedulerApplication() {}

    public static void main(String[] args) {
        var service = new BuildJobScheduler();
        var created = service.scheduleBuild("sample-repository", "sample-branch", "sample-agentId");
        System.out.println("Created: " + created);
        var progressed = service.startBuild(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total jobs: " + service.findAll().size());
    }
}
