package com.enterprise.rag.system.infra.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.enterprise.rag.system.domain.entity.SysUserRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * Mapper for user-role relations.
 */
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {
}

