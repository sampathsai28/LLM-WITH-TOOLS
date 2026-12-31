package com.llm.rawtalk.llmRT;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SummarizeController {

    
    private final SummarizeService summarizeService;

    public SummarizeController(SummarizeService summarizeService) {
        this.summarizeService = summarizeService;
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody String ticket) {
        return summarizeService.summarize(ticket);
    }

    @DeleteMapping
    public void clearchat() {
        summarizeService.clearHistory();
    }
}
