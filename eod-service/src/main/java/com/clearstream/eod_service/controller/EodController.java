package com.clearstream.eod_service.controller;

import com.clearstream.eod_service.service.EodService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/eod")
public class EodController {

    private final EodService service;

    public EodController(EodService service) {
        this.service = service;
    }

    @PostMapping("/run")
    public String runEod() {
        service.runEod();
        return "EOD Process Completed";
    }
}