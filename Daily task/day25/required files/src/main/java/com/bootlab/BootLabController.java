package com.bootlab;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BootLabController {

    private final AppSettingsProperties settings;

    public BootLabController(AppSettingsProperties settings) {
        this.settings = settings;
    }

    @GetMapping("/api/settings")
    public AppSettingsProperties getSettings() {
        return settings;
    }
}
