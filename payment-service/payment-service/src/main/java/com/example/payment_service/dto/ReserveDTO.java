package com.example.payment_service.dto;

import java.time.LocalDateTime;

public record ReserveDTO(Long idReserve, LocalDateTime checkIn,
                         LocalDateTime checkOut, boolean active) {}
