package domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Refund {
    private int refundId;
    private int cancellationId;
    private int paymentId;
    private BigDecimal refundAmount;
    private RefundStatus refundStatus;
    private String refundReference;
    private LocalDateTime refundDate;
    private LocalDateTime createdAt;

    public Refund(int refundId, int cancellationId, int paymentId, BigDecimal refundAmount, RefundStatus refundStatus, String refundReference, LocalDateTime refundDate, LocalDateTime createdAt) {
        this.refundId = refundId;
        this.cancellationId = cancellationId;
        this.paymentId = paymentId;
        this.refundAmount = refundAmount;
        this.refundStatus = refundStatus;
        this.refundReference = refundReference;
        this.refundDate = refundDate;
        this.createdAt = createdAt;
    }

    public int getRefundId() { return refundId; }
    public void setRefundId(int refundId) { this.refundId = refundId; }
    public int getCancellationId() { return cancellationId; }
    public void setCancellationId(int cancellationId) { this.cancellationId = cancellationId; }
    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }
    public BigDecimal getRefundAmount() { return refundAmount; }
    public void setRefundAmount(BigDecimal refundAmount) { this.refundAmount = refundAmount; }
    public RefundStatus getRefundStatus() { return refundStatus; }
    public void setRefundStatus(RefundStatus refundStatus) { this.refundStatus = refundStatus; }
    public String getRefundReference() { return refundReference; }
    public void setRefundReference(String refundReference) { this.refundReference = refundReference; }
    public LocalDateTime getRefundDate() { return refundDate; }
    public void setRefundDate(LocalDateTime refundDate) { this.refundDate = refundDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}