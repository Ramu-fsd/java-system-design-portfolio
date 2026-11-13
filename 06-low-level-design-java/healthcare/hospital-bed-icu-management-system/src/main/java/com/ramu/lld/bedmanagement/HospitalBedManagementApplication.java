package com.ramu.lld.bedmanagement;

public final class HospitalBedManagementApplication {
    private HospitalBedManagementApplication() {}

    public static void main(String[] args) {
        var service = new HospitalBedManagementService();
        var created = service.allocateBed("sample-patientId", "sample-wardId", "sample-bedId");
        System.out.println("Created: " + created);
        var progressed = service.dischargePatient(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total allocations: " + service.findAll().size());
    }
}
