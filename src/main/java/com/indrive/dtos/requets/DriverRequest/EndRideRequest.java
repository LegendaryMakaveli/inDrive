package com.indrive.dtos.requets.DriverRequest;

import lombok.Data;

@Data
public class EndRideRequest {
    private String driverId;
    private String rideId;
}
