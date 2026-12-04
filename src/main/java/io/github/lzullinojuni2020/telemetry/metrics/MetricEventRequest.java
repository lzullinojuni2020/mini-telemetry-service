package io.github.lzullinojuni2020.telemetry.metrics;

import java.time.Instant;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MetricEventRequest(
    @NotBlank @Size(max = 100) String service,
    @NotBlank @Size(max = 100) String name,
    @NotNull Double value,
    @NotNull Instant timestamp
) {}
