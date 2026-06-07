package com.example.SpringAI.service;

import java.io.FileOutputStream;
import java.io.IOException;

import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.OpenAiAudioSpeechOptions;
//import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.stereotype.Service;

@Service
public class AudioService {

	private final OpenAiAudioSpeechModel audioModel;
	public AudioService(OpenAiAudioSpeechModel audioModel) {
		this.audioModel = audioModel;
	}
	
	public String convertTextToSpeech(String text) {
		System.out.println("Prompt is " + text);
		OpenAiAudioSpeechOptions options = OpenAiAudioSpeechOptions.builder()
				.model("gpt-4o-mini-tts")
				//.voice(OpenAiAudioApi.SpeechRequest.Voice.SHIMMER)
				//.responseFormat(OpenAiAudioApi.SpeechRequest.AudioResponseFormat.MP3)
				.speed(1.0)
				.build();
		
		
		TextToSpeechPrompt speechPrompt = new TextToSpeechPrompt(text, options);
		TextToSpeechResponse response = audioModel.call(speechPrompt);
		
		byte[] audio = response.getResult().getOutput();
		
		//convert byte array to mp3 file
		try (FileOutputStream f = new FileOutputStream("06_june_output_voice.mp3")) {
			f.write(audio);
			System.out.println("Audio file saved as 06_june_output_voice.mp3");
		} catch (IOException e) {
			e.printStackTrace();
		}
		return "Audio generation successful. Check mp3 file.";
	}
}
