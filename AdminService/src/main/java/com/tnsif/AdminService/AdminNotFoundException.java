package com.tnsif.AdminService;


public class AdminNotFoundException extends RuntimeException {
   
	 
	private static final long serialVersionUID = 1L;

	public AdminNotFoundException(String message) {
        super(message);
    }
}
