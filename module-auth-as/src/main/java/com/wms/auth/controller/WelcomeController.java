package com.wms.auth.controller;

import com.wms.auth.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class WelcomeController {
    private final BuildProperties buildProperties;
    private final UserRepo userRepo;

    @Autowired
    public WelcomeController(BuildProperties buildProperties, UserRepo userRepo) {
        this.buildProperties = buildProperties;
        this.userRepo = userRepo;
    }

    @GetMapping
    public String welcome(){
        String version = buildProperties == null || buildProperties.getVersion() == null ? "" : buildProperties.getVersion();
        return "Welcome to POS Auth Server. Current Version is :" + version;
    }


}
