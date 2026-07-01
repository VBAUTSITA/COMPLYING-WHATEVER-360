package com.claro.ran360.bff.baseline;

import com.claro.ran360.bff.baseline.dto.BaselineGraph01Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph02Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph03Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph04Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph05Dto;
import org.springframework.stereotype.Service;

import java.util.List;

/** Thin orchestration over {@link BaselineRepository}; controllers stay JDBC-free. */
@Service
public class BaselineService {

    private final BaselineRepository repository;

    public BaselineService(BaselineRepository repository) {
        this.repository = repository;
    }

    public List<BaselineGraph01Dto> getGraph01() {
        return repository.findGraph01();
    }

    public List<BaselineGraph02Dto> getGraph02() {
        return repository.findGraph02();
    }

    public List<BaselineGraph03Dto> getGraph03() {
        return repository.findGraph03();
    }

    public List<BaselineGraph04Dto> getGraph04() {
        return repository.findGraph04();
    }

    public List<BaselineGraph05Dto> getGraph05() {
        return repository.findGraph05();
    }
}
