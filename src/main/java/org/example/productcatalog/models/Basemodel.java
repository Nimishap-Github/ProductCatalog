package org.example.productcatalog.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public abstract class Basemodel {

    private Long id;

    private Date createdAt;

    private Date lastUpdatedAt;

    private State state; // for soft delete, no permenent delete


}
