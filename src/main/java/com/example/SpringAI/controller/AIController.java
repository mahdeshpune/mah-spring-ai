package com.example.SpringAI.controller;

import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringAI.service.AudioService;
import com.example.SpringAI.service.ChatService;
import com.example.SpringAI.service.ImageService;

@RestController
public class AIController {

	@Autowired
	private ChatService chatService;
	
	@Autowired
	private AudioService audioService;
	
	@Autowired
	private ImageService imageService;
	
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Cloud Platform!";
	}
	
	@GetMapping("/ask")
	public String askAI(@RequestParam String prompt) {
		return chatService.askAI(prompt);
	}
	
	@GetMapping("/generate-audio")
	public String generateAudio(@RequestParam String text) {
		return chatService.askAI(audioService.convertTextToSpeech(text));
	}
	
	@GetMapping("/generate-image")
	public String generateImage(@RequestParam String prompt) {
		return imageService.generateImage(prompt);
	}
}
