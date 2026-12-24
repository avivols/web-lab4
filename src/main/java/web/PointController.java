package web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

import org.springframework.ui.Model;

@Controller
public class PointController{

    private final ResultBean resultBean;
    private final AreaChecker areaChecker = new AreaChecker();

    public PointController(ResultBean resultBean){
        this.resultBean = resultBean;
    }

    @ModelAttribute("resultBean")
    public ResultBean getResultBean(){
        return resultBean;
    }

    @GetMapping("/")
    public String showForm(){
        return "form";
    }


    @PostMapping("/check")
    public String checkPoint(@RequestParam("x") BigDecimal x,
                             @RequestParam("y") BigDecimal y,
                             @RequestParam("r") BigDecimal r,
                             @RequestParam(name="fromGraph", defaultValue="false") boolean fromGraph,
                             Model model){
        if ((!fromGraph && (!isInRange(x, -3, 5)
                || x.stripTrailingZeros().scale() > 0
                || !isInRange(y, -5, 3)))
                || !isInRange(r, 1, 5)
                || r.stripTrailingZeros().scale() > 0){
            model.addAttribute("error", "Проверьте значения X, Y и R");
            return "form";
        }
        boolean hit = areaChecker.isInArea(x, y, r);
        resultBean.addResult(new Result(x, y, r, hit));

        model.addAttribute("selectedR", r.stripTrailingZeros().toPlainString());
        return "form";
    }

    private boolean isInRange(BigDecimal value,int min, int max){
        return value.compareTo(BigDecimal.valueOf(min)) >= 0
                && value.compareTo(BigDecimal.valueOf(max)) <=0 ;
    }
}