package com.example.entity.models;

import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class ExactLocation extends BaseModel {

    private Double latitude;
    private Double longitude;
}
