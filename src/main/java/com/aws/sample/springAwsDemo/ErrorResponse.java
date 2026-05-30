package com.aws.sample.springAwsDemo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class ErrorResponse {

	private String message;
	private int status;
	private LocalDate timeStamp;
	private List<String> messages;
	
	public ErrorResponse() {
		
	}
	
	public ErrorResponse(String message, int status, LocalDate timeStamp) {
		super();
		this.message = message;
		this.status = status;
		this.timeStamp = timeStamp;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public LocalDate getTimeStamp() {
		return timeStamp;
	}

	public void setTimeStamp(LocalDate timeStamp) {
		this.timeStamp = timeStamp;
	}
	
	public void addMessages(String message) {
		
		if(messages == null) {
			messages = new ArrayList<String>();
		}
		messages.add(message);
	}
	
}
