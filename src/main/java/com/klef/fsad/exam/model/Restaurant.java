package com.klef.fsad.exam.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name="restaurant")
public class Restaurant {
	@Id
	private Long id;
	private String name;
	private LocalDate date;
	private String status;
	private String location;
	private Long capacity;
	
}
