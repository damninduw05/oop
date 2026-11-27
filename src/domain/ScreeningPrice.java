package domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ScreeningPrice {
    private int screeningPriceId;
    private int screeningId;
    private SeatType seatType;
    private BigDecimal price;
    private LocalDateTime createdAt;

    public ScreeningPrice(int screeningPriceId, int screeningId, SeatType seatType, BigDecimal price, LocalDateTime createdAt) {
        this.screeningPriceId = screeningPriceId;
        this.screeningId = screeningId;
        this.seatType = seatType;
        this.price = price;
        this.createdAt = createdAt;
    }

    public int getScreeningPriceId() { return screeningPriceId; }
    public void setScreeningPriceId(int screeningPriceId) { this.screeningPriceId = screeningPriceId; }
    public int getScreeningId() { return screeningId; }
    public void setScreeningId(int screeningId) { this.screeningId = screeningId; }
    public SeatType getSeatType() { return seatType; }
    public void setSeatType(SeatType seatType) { this.seatType = seatType; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}