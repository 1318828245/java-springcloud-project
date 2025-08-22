package com.msj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.msj.model.acl.Permission;
import org.mapstruct.Mapper;

@Mapper
public interface PermissionMapper extends BaseMapper<Permission> {
}
