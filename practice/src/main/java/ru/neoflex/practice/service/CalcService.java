package ru.neoflex.practice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.neoflex.practice.model.CalcTabModel;
import ru.neoflex.practice.repository.CalcRepository;
import java.util.List;


@Service
@RequiredArgsConstructor
public class CalcService {

    private final CalcRepository repo;

    public Integer plus(Integer a, Integer b) {
        return saveAndReturnResult(a, b, "plus", a + b);
    }

    public Integer minus(Integer a, Integer b) {
        return saveAndReturnResult(a, b, "minus", a - b);
    }

    private Integer saveAndReturnResult(Integer a, Integer b, String operation, Integer result) {
        CalcTabModel model = new CalcTabModel();
        model.setA(a);
        model.setB(b);
        model.setOperation(operation);
        model.setResult(result);
        repo.save(model);
        return result;
    }

    public List<CalcTabModel> getAllCalculations() {
        return repo.findAll();
    }
}
