package com.notification;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeAuditToken {
    public String getInfo() {
        return "PrototypeAuditToken@" + Integer.toHexString(System.identityHashCode(this));
    }
}
