package domain;

import java.math.BigDecimal;

public class BookingSeat {
    private int bookingSeatId;
    private int bookingId;
    private int screeningId;
    private int seatId;
    private BigDecimal price;

    public BookingSeat(int bookingSeatId, int bookingId, int screeningId, int seatId, BigDecimal price) {
        this.bookingSeatId = bookingSeatId;
        this.bookingId = bookingId;
        this.screeningId = screeningId;
        this.seatId = seatId;
        this.price = price;
    }

    public int getBookingSeatId() { return bookingSeatId; }
    public void setBookingSeatId(int bookingSeatId) { this.bookingSeatId = bookingSeatId; }
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public int getScreeningId() { return screeningId; }
    public void setScreeningId(int screeningId) { this.screeningId = screeningId; }
    public int getSeatId() { return seatId; }
    public void setSeatId(int seatId) { this.seatId = seatId; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}