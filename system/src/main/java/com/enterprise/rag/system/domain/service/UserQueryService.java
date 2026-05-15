package com.enterprise.rag.system.domain.service;

import com.enterprise.rag.system.api.dto.UserMeResponse;

/**
 * User query service.
 */
public interface UserQueryService {

    /**
     * Loads profile for current user.
     *
     * @param userId user id
     * @return profile
     */
    UserMeResponse me(long userId);
}

