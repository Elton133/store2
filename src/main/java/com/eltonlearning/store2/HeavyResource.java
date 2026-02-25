package com.eltonlearning.store2;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

@Controller
@Lazy
public class HeavyResource {

    public HeavyResource() {
        System.out.println("Heavy resource created");
    }
}
