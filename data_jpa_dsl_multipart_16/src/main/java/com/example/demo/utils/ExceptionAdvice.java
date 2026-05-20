package com.example.demo.utils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.example.demo.exceptions.ElementNotFoundException;
import com.example.demo.model.ErrorInfo;

@RestControllerAdvice
public class ExceptionAdvice {

	
	ReloadableResourceBundleMessageSource messageSource;
	
	
	public ExceptionAdvice(ReloadableResourceBundleMessageSource messageSource) {
		super();
		this.messageSource = messageSource;
	}

	@ExceptionHandler(exception = RuntimeException.class)
	public ErrorInfo handleRunTimeException(ElementNotFoundException ex, WebRequest request,Locale locale) {
		
	    Object[] args = new Object[]{ex.getId()};
	    
	    String message = messageSource.getMessage("element.notfound", args, locale);
	    
		return new ErrorInfo(LocalDateTime.now(),message, 
				request.getDescription(false));
	}
	
	@ExceptionHandler(exception = MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> entityValidationException(BindException ex, WebRequest request) {
		
	    Map<String, String> errors = new HashMap<>();
	    
	     ex.getBindingResult().getFieldErrors().forEach(error -> 
	        errors.put(error.getField(), error.getDefaultMessage())
	    );

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}

	
	
}

