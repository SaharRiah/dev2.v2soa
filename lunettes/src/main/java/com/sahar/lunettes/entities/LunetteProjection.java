package com.sahar.lunettes.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "marqueLunette", types = { Lunette.class })
public interface LunetteProjection {
    String getMarque();
}
