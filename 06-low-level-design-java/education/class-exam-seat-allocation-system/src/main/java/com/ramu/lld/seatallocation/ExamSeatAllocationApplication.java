package com.ramu.lld.seatallocation;

public final class ExamSeatAllocationApplication {
    private ExamSeatAllocationApplication() {}

    public static void main(String[] args) {
        var service = new ExamSeatAllocationService();
        var created = service.allocateSeat("sample-studentId", "sample-examId", "sample-seatId");
        System.out.println("Created: " + created);
        var progressed = service.confirmAllocation(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total allocations: " + service.findAll().size());
    }
}
