package web;

import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class ResultBean{
    private LocalDateTime lastClearedAt;
    private final List<Result> results = new ArrayList<>();

    public LocalDateTime getLastClearedAt(){ return lastClearedAt;}

    public void clear(){
        results.clear();
        lastClearedAt = LocalDateTime.now();
    }

    public ResultBean(){}

    public List<Result> getResults(){ return results; }

    public void addResult(Result result) { results.add(result);}
}
