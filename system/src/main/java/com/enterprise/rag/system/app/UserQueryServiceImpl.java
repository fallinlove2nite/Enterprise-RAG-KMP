package com.enterprise.rag.system.app;

import com.enterprise.rag.common.exception.BizException;
import com.enterprise.rag.common.exception.ErrorCode;
import com.enterprise.rag.system.api.dto.UserMeResponse;
import com.enterprise.rag.system.domain.entity.SysUser;
import com.enterprise.rag.system.domain.service.UserQueryService;
import com.enterprise.rag.system.infra.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Default implementation of user query service.
 */
@Service
public class UserQueryServiceImpl implements UserQueryService {

    private final SysUserMapper sysUserMapper;

    public UserQueryServiceImpl(SysUserMapper sysUserMapper) {
        this.sysUserMapper = sysUserMapper;
    }

    @Override
    public UserMeResponse me(long userId) {
        SysUser user = sysUserMapper.selectById(userId);
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "User not found");
        }
        List<String> roles = sysUserMapper.selectRoleCodesByUserId(userId);
        return new UserMeResponse(user.getId(), user.getUsername(), roles);
    }
}

