package com.enterprise.rag.system.infra.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.enterprise.rag.system.domain.entity.SysRolePermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * Mapper for role-permission relations.
 */
@Mapper
public interface SysRolePermissionMapper extends BaseMapper<SysRolePermission> {
}

