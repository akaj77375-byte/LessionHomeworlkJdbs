package org.example.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Job {
    private Long id;
    private String position;
    private String profession;
    private String description;
    private int experience;

}