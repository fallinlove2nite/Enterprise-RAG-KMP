package com.enterprise.rag.system.infra.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.enterprise.rag.system.domain.entity.SysPermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * Mapper for permissions.
 */
@Mapper
public interface SysPermissionMapper extends BaseMapper<SysPermission> {
}

