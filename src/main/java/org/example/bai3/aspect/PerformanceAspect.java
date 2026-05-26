package org.example.bai3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around(
            "execution(* org.example.bai3.service.InventoryService.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        try {

            Object result = joinPoint.proceed();

            long executionTime =
                    System.currentTimeMillis() - start;

            log.info(
                    "Hàm {} chạy mất {} ms",
                    joinPoint.getSignature().getName(),
                    executionTime);

            if (executionTime > 500) {

                log.warn(
                        "[Performance Alert] Hàm {} quá chậm ({} ms)",
                        joinPoint.getSignature().getName(),
                        executionTime);
            }

            return result;

        } catch (IllegalArgumentException e) {

            log.warn(
                    "Lỗi nghiệp vụ tại {} : {}",
                    joinPoint.getSignature().getName(),
                    e.getMessage());

            throw e;

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi Database tại {}",
                    joinPoint.getSignature().getName(),
                    e);

            throw e;

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống tại {}",
                    joinPoint.getSignature().getName(),
                    e);

            throw e;
        }
    }
}
