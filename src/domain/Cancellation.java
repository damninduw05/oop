package domain;

import java.time.LocalDateTime;

public class Cancellation {
    private int cancellationId;
    private int bookingId;
    private int cancelledBy;
    private String cancellationReason;
    private LocalDateTime cancellationDate;
    private boolean refundEligible;

    public Cancellation(int cancellationId, int bookingId, int cancelledBy, String cancellationReason, LocalDateTime cancellationDate, boolean refundEligible) {
        this.cancellationId = cancellationId;
        this.bookingId = bookingId;
        this.cancelledBy = cancelledBy;
        this.cancellationReason = cancellationReason;
        this.cancellationDate = cancellationDate;
        this.refundEligible = refundEligible;
    }

    public int getCancellationId() { return cancellationId; }
    public void setCancellationId(int cancellationId) { this.cancellationId = cancellationId; }
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public int getCancelledBy() { return cancelledBy; }
    public void setCancelledBy(int cancelledBy) { this.cancelledBy = cancelledBy; }
    public String getCancellationReason() { return cancellationReason; }
    public void setCancellationReason(String cancellationReason) { this.cancellationReason = cancellationReason; }
    public LocalDateTime getCancellationDate() { return cancellationDate; }
    public void setCancellationDate(LocalDateTime cancellationDate) { this.cancellationDate = cancellationDate; }
    public boolean isRefundEligible() { return refundEligible; }
    public void setRefundEligible(boolean refundEligible) { this.refundEligible = refundEligible; }
}