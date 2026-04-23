package com.snhu.sslserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

@SpringBootApplication
public class SslServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}

//FIXME: Add route to enable check sum return of static data example:  String data = "Hello World Check Sum!";
@RestController
public class ChecksumController{
	
@GetMapping("/hash")
public String getChecksum() {
	//identification information
	String name = "Mari Gridley";
	String data = name + "'s Artemis Checksum Report";
	
	// Generate a 256 big hash from the name of the report
	String hash = generateHash(data);
	
	//return the identification, and the hash
	return data + "<p>SHA-256 Checksum: " + hash + "</p>";
	
}

private String generateHash(String input) {
	try {
		//initialize MessageDigest, with SHA-256 encryption
		MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
		
		//convert input string to bytes using UTF-8, generate hash array
		byte[] encodedhash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
		
		//Convert byte array to hexadecimal
		StringBuilder hexString = new StringBuilder();
		for (byte b : encodedhash) {
			String hex = Integer.toHexString(0xff & b);
			if (hex.length() == 1) {
				hexString.append('0');
			}
			hexString.append(hex);
		}
		return hexString.toString();
	}
	
	catch (Exception e) {
		//Error for hashing exceptions
		return "Error generating hash: " + e.getMessage();
		
		
						}

		}
	}
}
					
			
		