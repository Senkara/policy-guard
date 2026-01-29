package com.yigit.policyguard;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {
    private final PolicyEngine policyEngine=new PolicyEngine();
    @GetMapping("/decision")
    public String decision(){
        boolean allowed=policyEngine.decide();
        if(allowed){
            return "ALLOWED";
        }else{
            return "DENIED";
        }
    }
}


