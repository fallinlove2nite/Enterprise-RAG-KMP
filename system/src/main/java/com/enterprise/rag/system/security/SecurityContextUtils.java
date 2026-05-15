package com.enterprise.rag.system.security;

import com.enterprise.rag.common.exception.BizException;
import com.enterprise.rag.common.exception.ErrorCode;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Helper to access current authenticated principal.
 */
public final class SecurityContextUtils {

    private SecurityContextUtils() {
    }

    public static SecurityUserPrincipal currentPrincipal() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getPrincipal() == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED, ErrorCode.UNAUTHORIZED.getDefaultMessage());
        }

        Object principal = authentication.getPrincipal();
        if (principal instanceof SecurityUserPrincipal p) {
            return p;
        }
        throw new BizException(ErrorCode.UNAUTHORIZED, ErrorCode.UNAUTHORIZED.getDefaultMessage());
    }
}

