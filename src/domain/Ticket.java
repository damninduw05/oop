package domain;

import java.time.LocalDateTime;

public class Ticket {
    private int ticketId;
    private int bookingSeatId;
    private String ticketCode;
    private LocalDateTime issuedAt;
    private TicketStatus ticketStatus;

    public Ticket(int ticketId, int bookingSeatId, String ticketCode, LocalDateTime issuedAt, TicketStatus ticketStatus) {
        this.ticketId = ticketId;
        this.bookingSeatId = bookingSeatId;
        this.ticketCode = ticketCode;
        this.issuedAt = issuedAt;
        this.ticketStatus = ticketStatus;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public int getBookingSeatId() {
        return bookingSeatId;
    }

    public void setBookingSeatId(int bookingSeatId) {
        this.bookingSeatId = bookingSeatId;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(TicketStatus ticketStatus) {
        this.ticketStatus = ticketStatus;
    }
}
