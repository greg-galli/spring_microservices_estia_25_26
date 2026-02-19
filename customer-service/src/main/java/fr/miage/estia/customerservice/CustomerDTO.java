package fr.miage.estia.customerservice;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CustomerDTO {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
}
