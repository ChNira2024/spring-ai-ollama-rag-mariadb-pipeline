package springai.ollama.rag.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springai.ollama.rag.service.IRagService;

@RestController
@RequestMapping("/rag")
public class RagController {

    private final IRagService iRagService;

    public RagController(IRagService iRagService) {
        this.iRagService = iRagService;
    }


    // 🔹 Ask Question
    @GetMapping("/ask")
    public String ask(@RequestParam String question) {
        return iRagService.askQuestion(question);
    }
    
}