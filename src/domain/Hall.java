package domain;

import java.time.LocalDateTime;

public class Hall {
    private int hallId;
    private int branchId;
    private String hallName;
    private int capacity;
    private HallType hallType;
    private HallStatus hallStatus;
    private LocalDateTime createdAt;

    public Hall(int hallId, int branchId, String hallName, int capacity, HallType hallType, HallStatus hallStatus, LocalDateTime createdAt) {
        this.hallId = hallId;
        this.branchId = branchId;
        this.hallName = hallName;
        this.capacity = capacity;
        this.hallType = hallType;
        this.hallStatus = hallStatus;
        this.createdAt = createdAt;
    }

    public int getHallId() { return hallId; }
    public void setHallId(int hallId) { this.hallId = hallId; }
    public int getBranchId() { return branchId; }
    public void setBranchId(int branchId) { this.branchId = branchId; }
    public String getHallName() { return hallName; }
    public void setHallName(String hallName) { this.hallName = hallName; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public HallType getHallType() { return hallType; }
    public void setHallType(HallType hallType) { this.hallType = hallType; }
    public HallStatus getHallStatus() { return hallStatus; }
    public void setHallStatus(HallStatus hallStatus) { this.hallStatus = hallStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}