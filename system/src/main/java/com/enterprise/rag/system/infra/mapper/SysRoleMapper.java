package com.enterprise.rag.system.infra.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.enterprise.rag.system.domain.entity.SysRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * Mapper for roles.
 */
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {
}

