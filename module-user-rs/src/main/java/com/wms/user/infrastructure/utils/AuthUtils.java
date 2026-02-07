package com.wms.user.infrastructure.utils;

import com.wms.commons.utils.NumberUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

@Slf4j
public class AuthUtils {

    public static Long getCurrentUserId() {
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getPrincipal() instanceof Jwt  principal) {
                return NumberUtils.parseLong(principal.getClaimAsString("id"));
            }
        } catch (Exception e) {
            log.error("getCurrentUserId:", e);
        }
        return 0L;
    }

    public static Integer getCurrentCompanyId() {
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getPrincipal() instanceof Jwt  principal) {
                return NumberUtils.parseInt(principal.getClaimAsString("companyId"));
            }
        } catch (Exception e) {
            log.error("getCurrentCompanyId: ", e);
        }
        return 0;
    }

    public static Integer getCurrentDepartmentId() {
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getPrincipal() instanceof Jwt  principal) {
                return NumberUtils.parseInt(principal.getClaimAsString("departmentId"));
            }
        } catch (Exception e) {
            log.error("getCurrentDepartmentId: ", e);
        }
        return 0;
    }

}
