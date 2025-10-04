package com.codegnan.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HospitalGlobalExceptionHandler {
     
	private static final Logger log=LoggerFactory.getLogger(HospitalGlobalExceptionHandler.class);
	
	// Doctor Not Found Exception.
	@ExceptionHandler(InvalidDoctorIdException.class)
	public ResponseEntity<ErrorAPI> handleInvalidDoctorId(InvalidDoctorIdException ex){
		log.error("InavlidDoctorIdException:{}",ex.getMessage());
		ErrorAPI error=new ErrorAPI();
		error.setLocalDateTime(LocalDateTime.now());
		error.setMessage(ex.getMessage());
		error.setError("Doctor not Found");
		error.setStatus(HttpStatus.NOT_FOUND.getReasonPhrase());
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
				
	}
	//Patient Not Found Exception.
	@ExceptionHandler(InvalidPatientIdException.class)
	public ResponseEntity<ErrorAPI> handleInvalidPatientId(InvalidPatientIdException ex){
		log.error("InavlidPatientIdException:{}",ex.getMessage());
		ErrorAPI error=new ErrorAPI();
		error.setLocalDateTime(LocalDateTime.now());
		error.setMessage(ex.getMessage());
		error.setError("Patient not Found");
		error.setStatus(HttpStatus.NOT_FOUND.getReasonPhrase());
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
				
	}
	//Visit Not Found Exception
	@ExceptionHandler(InvalidVisitIdException.class)
	public ResponseEntity<ErrorAPI> handleInvalidVisitId(InvalidVisitIdException ex){
		log.error("InavlidVisitIdException:{}",ex.getMessage());
		ErrorAPI error=new ErrorAPI();
		error.setLocalDateTime(LocalDateTime.now());
		error.setMessage(ex.getMessage());
		error.setError("Visit not Found");
		error.setStatus(HttpStatus.NOT_FOUND.getReasonPhrase());
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
				
	}
	//invalid date formate Exception
	@ExceptionHandler(InvalidDateFormatException.class)
	public ResponseEntity<ErrorAPI> handleInvalidDateFormat(InvalidDateFormatException ex){
		log.error("InavlidDateFormatException:{}",ex.getMessage());
		ErrorAPI error=new ErrorAPI();
		error.setLocalDateTime(LocalDateTime.now());
		error.setMessage(ex.getMessage());
		error.setError("invalid Date Format ");
		error.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
				
	}
	// Validation errors exception(Bean Validation,@NotNull,@Size..etc)
	@ExceptionHandler(MethodArgumentNotValidException .class)
	public ResponseEntity<ErrorAPI> handleValidationErrors(MethodArgumentNotValidException ex){
		String errors=ex.getBindingResult().getFieldErrors().stream().map(obj->obj.getField()+":"+obj.getDefaultMessage()).collect(Collectors.joining(","));
		
		ErrorAPI error=new ErrorAPI();
		error.setLocalDateTime(LocalDateTime.now());
		error.setMessage(ex.getMessage());
		error.setError("Validation Failed");
		error.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
				
	}
	// Handle MalFormedJson
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorAPI> handleMalFormedJson(HttpMessageNotReadableException ex){
		log.error("MalFormed Json:{}",ex.getMessage());
		ErrorAPI error=new ErrorAPI();
		error.setLocalDateTime(LocalDateTime.now());
		error.setMessage("Mal Formed Json Request");
		error.setError("invalid Input ");
		error.setStatus(HttpStatus.BAD_REQUEST.getReasonPhrase());
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
				
	}
	//General Error (Catch the all other exception can handle them)
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorAPI> handleGeneralError(Exception ex){
		log.error("Internal Server Error:{}",ex.getMessage());
		ErrorAPI error=new ErrorAPI();
		error.setLocalDateTime(LocalDateTime.now());
		error.setMessage(ex.getMessage());
		error.setError("Un Excepted Error");
		error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
				
	}
}
