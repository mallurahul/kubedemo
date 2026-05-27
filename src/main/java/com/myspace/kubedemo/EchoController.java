package com.myspace.kubedemo;

import java.util.Map;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EchoController {

    private EchoProperties echoProperties;

    public EchoController(EchoProperties echoProperties) {
        this.echoProperties = echoProperties;
    }

    @PostMapping("/echo")
    public EchoResponse echo(@Valid @RequestBody EchoRequest request) {
        EchoResponse response = new EchoResponse();

        if(!echoProperties.isEnabled()) {
            response.setMessage("Echo is disabled");
            return response;
        }
        response.setMessage(request.getMessage());
        response.setSender(request.getSender());
        response.setCount(request.getCount());
        response.setPrefix(echoProperties.getPrefix());
        response.setSuffix(echoProperties.getSuffix());
        return response;
    }
}
