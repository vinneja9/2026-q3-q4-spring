package simple.simpleboard.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import simple.simpleboard.domain.Writing;
import simple.simpleboard.service.WritingService;
import org.springframework.web.bind.annotation.PostMapping;




@Controller 
public class WritingController {
    private final WritingService writingService;

    WritingController(WritingService writingService){
        this.writingService=writingService;
    }

    @GetMapping("/writing/allwriting")
    public String createList(Model model){
        List<Writing> writing = writingService.showAllWriting();
        model.addAttribute("writing",writing);
        return "writing/allwriting";
    }

    @GetMapping("/writing/new")
    public String createForm() {
        return "writing/new";
    }

    @PostMapping("/writing/new")
    public String createWriting(WritingForm Form) {
        Writing writing = new Writing();
        writing.setName(Form.getName());
        writing.setText(Form.getText());
        writing.setTitle(Form.getTitle());
        writing.setCode(Form.getCode());
        writingService.makeWriting(writing);
        return "redirect:/";
    }
    
    @GetMapping("/writing/{id}")
    public String createTextpage(@PathVariable("id") Long id, Model model) {
        Writing writing = writingService.showWritingById(id).get();
        model.addAttribute("writing", writing);
        return "writing/text";
    }

    @PostMapping("/writing/{id}")
    public String removeWriting(@PathVariable("id") Long id, Model model, WritingForm Form) {
        Writing writing = writingService.showWritingById(id).get();
        if (Form.getCode().equals(writing.getCode())){}
        
        writingService.makeWriting(writing);
        return "writing/allwriting";
    }

    
    
}
