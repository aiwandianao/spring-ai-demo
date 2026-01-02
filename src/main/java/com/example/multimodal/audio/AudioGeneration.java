//package com.example.multimodal.audio;
//
//import org.springframework.ai.ZhiPuAI.ZhiPuAIAudioSpeechModel;
//import org.springframework.ai.ZhiPuAI.ZhiPuAIAudioSpeechOptions;
//import org.springframework.ai.ZhiPuAI.api.ZhiPuAIAudioApi;
//import org.springframework.ai.audio.tts.TextToSpeechPrompt;
//import org.springframework.ai.audio.tts.TextToSpeechResponse;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class AudioGeneration {
//
//    private final ZhiPuAIAudioSpeechModel audioSpeechModel;
//
//    public AudioGeneration(ZhiPuAIAudioSpeechModel audioSpeechModel) {
//        this.audioSpeechModel = audioSpeechModel;
//    }
//
//    @GetMapping("/speak")
//    public ResponseEntity<byte[]> generateSpeech(
//            @RequestParam(defaultValue = "It's a great time to be a Java & Spring Developer!") String text) {
//
//        var options = ZhiPuAIAudioSpeechOptions.builder()
//                .model("tts-1-hd") // or "tts-1-hd" for higher quality
//                .voice(ZhiPuAIAudioApi.SpeechRequest.Voice.ALLOY) // ALLOY, ECHO, FABLE, ONYX, NOVA, SHIMMER
//                .responseFormat(ZhiPuAIAudioApi.SpeechRequest.AudioResponseFormat.MP3)
//                .speed(1.0) // 0.25 to 4.0
//                .build();
//
//        TextToSpeechPrompt speechPrompt = new TextToSpeechPrompt(text, options);
//        TextToSpeechResponse response = audioSpeechModel.call(speechPrompt);
//
//        byte[] audioBytes = response.getResult().getOutput();
//
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_TYPE, "audio/mpeg")
//                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"speech.mp3\"")
//                .body(audioBytes);
//    }
//
//}
