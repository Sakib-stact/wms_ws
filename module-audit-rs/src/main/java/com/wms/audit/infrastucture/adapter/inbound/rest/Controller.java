package com.wms.audit.infrastucture.adapter.inbound.rest;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/audit")
@RestController
public class Controller {

    @PreAuthorize("hasPermission('ROLE_ADMIN', 'AUDIT_READ')")
    @GetMapping("/test")
    public String test() {
        return "Hello, Audit!";
    }
}
