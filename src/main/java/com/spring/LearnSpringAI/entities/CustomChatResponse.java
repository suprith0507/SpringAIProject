package com.spring.LearnSpringAI.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;



public record CustomChatResponse (

     String category,
     String jokeText,
     Double jokeScore,
     Boolean isNSFW)
{ } // use records for DTOs that dont need setter.used only for read and no write operations required.
//record is immutable. all fields in record are private final .
//java generates getters equals hashcode public constructor for a record.
//use lombok for mutable beans like entities . use record for readonly kind of beans like DTOs.
