package web;

import java.util.List;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StatisticsController {
    private final ResultBean resultBean;

    public StatisticsController(ResultBean resultBean){
        this.resultBean  = resultBean;
    }
    @GetMapping("/statistics")
    public String showStatistics(Model model){
        List<Result> results = resultBean.getResults();
        int hits = 0;

        for (Result result : results){
            if (result.isHit()){hits++;}
        }
        model.addAttribute("total", results.size());
        model.addAttribute("hits", hits);
        model.addAttribute("misses", results.size() - hits);
        model.addAttribute("lastClearedAt", resultBean.getLastClearedAt());

        return "statistics";
    }

    @PostMapping("/clear")
    public String clearResults(){
        resultBean.clear();
        return "redirect:/statistics";
    }
}
