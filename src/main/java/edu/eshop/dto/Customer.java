package edu.eshop.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@Getter
@Setter
public class Customer {
    private Integer id;
    private String name;
    private String mobile;
    private String address;
    private String city;
    private String gender;
}
