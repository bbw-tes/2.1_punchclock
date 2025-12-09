package ch.zli.m223.dto;

import java.time.LocalDateTime;

public class EntryDTO {
    private Long id;          // optional, z.B. beim Update oder Response
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private Long employeeId;  // nur die ID, nicht das ganze Employee-Objekt

    // Getter & Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDateTime checkIn) { this.checkIn = checkIn; }

    public LocalDateTime getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDateTime checkOut) { this.checkOut = checkOut; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
}
