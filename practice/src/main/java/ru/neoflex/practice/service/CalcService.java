package ru.neoflex.practice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.neoflex.practice.model.CalcTabModel;
import ru.neoflex.practice.repository.CalcRepository;

@Service
@RequiredArgsConstructor
public class CalcService {

    private final CalcRepository repository;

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
        repository.save(model);
        return result;
    }
}
