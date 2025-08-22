package com.msj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.msj.model.acl.RolePermission;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Repository;

@Repository
public interface RolePermissionMapper extends BaseMapper<RolePermission> {
}
