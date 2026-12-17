
package com.spb.dto;

import jakarta.validation.constraints.NotNull;
import com.spb.entity.ApplicationStatus;

public class StatusUpdateRequest {

    @NotNull(message = "Status is required")
    private ApplicationStatus status;

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }
}
