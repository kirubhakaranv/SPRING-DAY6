package com.example.demoSecurity.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor

@Data
//@Entity
public class Student {
    private int rno;
    private String name;
    private String technology;
}
