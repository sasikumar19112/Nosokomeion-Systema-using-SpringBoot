package com.codegnan.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorAPI {
	private String message;
	private String status;
	private String error;
	private LocalDateTime localDateTime;

}
