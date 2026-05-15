package com.enterprise.rag.system.api.controller;

import com.enterprise.rag.common.api.ApiResponse;
import com.enterprise.rag.system.api.dto.UserMeResponse;
import com.enterprise.rag.system.domain.service.UserQueryService;
import com.enterprise.rag.system.security.SecurityContextUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * User endpoints.
 */
@RestController
@RequestMapping("/api/system/users")
public class UserController {

    private final UserQueryService userQueryService;

    public UserController(UserQueryService userQueryService) {
        this.userQueryService = userQueryService;
    }

    /**
     * Returns profile of current user.
     */
    @GetMapping("/me")
    public ApiResponse<UserMeResponse> me() {
        long userId = SecurityContextUtils.currentPrincipal().getUserId();
        return ApiResponse.ok(userQueryService.me(userId));
    }
}

