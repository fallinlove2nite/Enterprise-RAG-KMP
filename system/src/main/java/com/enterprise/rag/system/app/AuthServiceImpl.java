package com.enterprise.rag.system.app;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.enterprise.rag.common.exception.BizException;
import com.enterprise.rag.common.exception.ErrorCode;
import com.enterprise.rag.common.security.JwtService;
import com.enterprise.rag.system.api.dto.TokenResponse;
import com.enterprise.rag.system.domain.entity.SysRole;
import com.enterprise.rag.system.domain.entity.SysUser;
import com.enterprise.rag.system.domain.entity.SysUserRole;
import com.enterprise.rag.system.domain.service.AuthService;
import com.enterprise.rag.system.infra.mapper.SysRoleMapper;
import com.enterprise.rag.system.infra.mapper.SysUserMapper;
import com.enterprise.rag.system.infra.mapper.SysUserRoleMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Default implementation of authentication service.
 */
@Service
public class AuthServiceImpl implements AuthService {

    private static final String DEFAULT_ROLE_CODE = "USER";

    private final SysUserMapper sysUserMapper;
    private final SysRoleMapper sysRoleMapper;
    private final SysUserRoleMapper sysUserRoleMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(SysUserMapper sysUserMapper,
                           SysRoleMapper sysRoleMapper,
                           SysUserRoleMapper sysUserRoleMapper,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService) {
        this.sysUserMapper = sysUserMapper;
        this.sysRoleMapper = sysRoleMapper;
        this.sysUserRoleMapper = sysUserRoleMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void register(String username, String rawPassword) {
        SysUser existing = sysUserMapper.selectOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        if (existing != null) {
            throw new BizException(ErrorCode.INVALID_ARGUMENT, "Username already exists");
        }

        SysUser user = new SysUser();
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setStatus(1);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        sysUserMapper.insert(user);

        SysRole role = sysRoleMapper.selectOne(new LambdaQueryWrapper<SysRole>().eq(SysRole::getCode, DEFAULT_ROLE_CODE));
        if (role == null) {
            role = new SysRole();
            role.setCode(DEFAULT_ROLE_CODE);
            role.setName("Default User");
            role.setCreatedAt(LocalDateTime.now());
            sysRoleMapper.insert(role);
        }

        SysUserRole userRole = new SysUserRole();
        userRole.setUserId(user.getId());
        userRole.setRoleId(role.getId());
        sysUserRoleMapper.insert(userRole);
    }

    @Override
    public TokenResponse login(String username, String rawPassword) {
        SysUser user = sysUserMapper.selectOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        if (user == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "Invalid username or password");
        }

        if (!passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "Invalid username or password");
        }

        List<String> roles = sysUserMapper.selectRoleCodesByUserId(user.getId());
        String accessToken = jwtService.generateAccessToken(user.getId(), user.getUsername(), roles);
        String refreshToken = jwtService.generateRefreshToken(user.getId(), user.getUsername(), roles);
        return new TokenResponse(accessToken, refreshToken);
    }
}

