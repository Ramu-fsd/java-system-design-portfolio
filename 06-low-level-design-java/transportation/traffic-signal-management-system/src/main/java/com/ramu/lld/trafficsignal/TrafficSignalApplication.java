package com.ramu.lld.trafficsignal;

public final class TrafficSignalApplication {
    private TrafficSignalApplication() {}

    public static void main(String[] args) {
        var service = new TrafficSignalController();
        var created = service.setPhase("sample-junctionId", "sample-approach", "sample-durationSeconds");
        System.out.println("Created: " + created);
        var progressed = service.advancePhase(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total signals: " + service.findAll().size());
    }
}
