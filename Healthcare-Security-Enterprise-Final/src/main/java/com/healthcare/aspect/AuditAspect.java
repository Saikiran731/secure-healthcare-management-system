package com.healthcare.aspect;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
@Aspect @Component
public class AuditAspect {
@After("@annotation(org.springframework.web.bind.annotation.PostMapping)")
public void logAction(){System.out.println("Audit log captured");}
}