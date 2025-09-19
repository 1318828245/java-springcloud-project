package com.atguigu.daijia.common.login;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class MaAspect {
    @Around("execution(* com.atguigu.daijia.*.controller.*.*(..)) && @annotation(ma)" )
    public void test(ProceedingJoinPoint proceedingJoinPoint, Ma ma){

    }
}
