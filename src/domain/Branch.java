package domain;

import java.time.LocalDateTime;

public class Branch {
    private int branchId;
    private String branchName;
    private String address;
    private String city;
    private String contactNumber;
    private BranchStatus branchStatus;
    private LocalDateTime createdAt;

    public Branch(int branchId, String branchName, String address, String city, String contactNumber, BranchStatus branchStatus, LocalDateTime createdAt) {
        this.branchId = branchId;
        this.branchName = branchName;
        this.address = address;
        this.city = city;
        this.contactNumber = contactNumber;
        this.branchStatus = branchStatus;
        this.createdAt = createdAt;
    }

    public int getBranchId() { return branchId; }
    public void setBranchId(int branchId) { this.branchId = branchId; }
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public BranchStatus getBranchStatus() { return branchStatus; }
    public void setBranchStatus(BranchStatus branchStatus) { this.branchStatus = branchStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}