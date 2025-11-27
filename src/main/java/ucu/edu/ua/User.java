package ucu.edu.ua;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

enum Gender {
    MALE, FEMALE
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private String name;
    
    @Builder.Default
    private int age = 0;
    
    private Gender gender;
    
    @Builder.Default
    private double weight = 0.0;
    
    @Builder.Default
    private double height = 0.0;
}