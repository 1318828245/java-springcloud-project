package com.msj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.msj.model.acl.Role;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleMapper extends BaseMapper<Role> {

}
