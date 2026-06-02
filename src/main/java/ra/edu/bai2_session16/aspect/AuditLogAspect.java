package ra.edu.bai2_session16.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
public class AuditLogAspect {

    @Pointcut("execution(* ra.edu.bai2_session16.controller.EmployeeController.getEmployees(..))")
    public void employeeListMethod() {}

    @After("employeeListMethod()")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        try {
            String methodName = joinPoint.getSignature().getName();
            String username = SecurityContextHolder.getContext()
                    .getAuthentication()
                    .getName();
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            System.out.println("[AUDIT LOG] Tài khoản '" + username +
                    "' đã gọi hàm '" + methodName +
                    "' vào lúc " + timestamp);

        } catch (Exception e) {
            System.err.println("[AUDIT LOG ERROR] Không thể ghi audit log: " + e.getMessage());
        }
    }
}