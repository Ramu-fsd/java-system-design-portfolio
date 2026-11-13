package com.ramu.lld.attendance;

public final class AttendanceApplication {
    private AttendanceApplication() {}

    public static void main(String[] args) {
        var service = new AttendanceService();
        var created = service.markPresent("sample-studentId", "sample-classId", "sample-attendanceDate");
        System.out.println("Created: " + created);
        var progressed = service.markAbsent(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total attendances: " + service.findAll().size());
    }
}
