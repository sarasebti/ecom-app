package com.sebti.customerservice.entities;

import org.springframework.data.rest.core.config.Projection;

public interface CustomerProjectionEmail {
    @Projection(name ="email", types = {Customer.class})

    public interface CustomerProjection {
        String getAEmail();
    }

}
