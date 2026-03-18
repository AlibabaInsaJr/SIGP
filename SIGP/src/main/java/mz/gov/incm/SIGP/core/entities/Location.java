package mz.gov.incm.SIGP.core.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationId;

    private String name;

    @Column(unique = true)
    private Integer code;

    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;
}