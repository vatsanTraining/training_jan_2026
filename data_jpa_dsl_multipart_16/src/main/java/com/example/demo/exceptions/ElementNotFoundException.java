package com.example.demo.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ElementNotFoundException extends Exception {

	private long id;
	
	
}
