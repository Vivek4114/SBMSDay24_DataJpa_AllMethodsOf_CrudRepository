package com.nit.main.entity;

import java.time.LocalDate;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Table(name = "Course_db")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Long id;
	
	@Nonnull
	@Column(name = "C_NAME")
	String courseName;
	@Nonnull
	@Column(name = "T_NAME")
	String trainerName;
	@Nonnull
	@Column(name = "DURATION")
	Integer duration;
	@Nonnull
	@Column(name = "FEE")
	Double fee;
	@Nonnull
	@Column(name = "STARTDATE")
	LocalDate startDate;
}
