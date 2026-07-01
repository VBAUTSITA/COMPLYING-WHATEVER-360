package com.claro.ran360.bff.baseline;

import com.claro.ran360.bff.baseline.dto.BaselineGraph01Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph02Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph03Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph04Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph05Dto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST equivalent of the legacy {@code baseline.controller.BaselineController}
 * {@code /baseline/data/graph01..05} endpoints, which already returned JSON
 * via {@code @ResponseBody}. Same five datasets, same shape, served under
 * {@code /api/baseline} for the Angular dashboard.
 */
@RestController
@RequestMapping("/api/baseline")
@Tag(name = "Baseline", description = "Baseline 4G dashboard datasets")
public class BaselineController {

    private final BaselineService service;

    public BaselineController(BaselineService service) {
        this.service = service;
    }

    @GetMapping("/graph01")
    @Operation(summary = "MO classes homologation counts by state (vw_plani_baseline_dash01)")
    public List<BaselineGraph01Dto> graph01() {
        return service.getGraph01();
    }

    @GetMapping("/graph02")
    @Operation(summary = "Parameter homologation counts by state (vw_plani_baseline_dash02)")
    public List<BaselineGraph02Dto> graph02() {
        return service.getGraph02();
    }

    @GetMapping("/graph03")
    @Operation(summary = "Overall parameter state distribution (vw_plani_baseline_dash03)")
    public List<BaselineGraph03Dto> graph03() {
        return service.getGraph03();
    }

    @GetMapping("/graph04")
    @Operation(summary = "Baseline totals for the dashboard KPI cards (vw_plani_baseline_dash04)")
    public List<BaselineGraph04Dto> graph04() {
        return service.getGraph04();
    }

    @GetMapping("/graph05")
    @Operation(summary = "Parameter compliance counts by region and MO class (vw_plani_baseline_dash05)")
    public List<BaselineGraph05Dto> graph05() {
        return service.getGraph05();
    }
}
