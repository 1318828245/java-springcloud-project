package com.msj.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.msj.model.acl.Role;
import com.msj.vo.acl.RoleQueryVo;

import java.util.Map;

public interface RoleService extends IService<Role> {
    IPage<Role> selectPage(Page<Role> pageParam, RoleQueryVo roleQueryVo);

    void saveAdminRole(Long adminId, Long[] roleId);

    Map<String, Object> getRoleByAdminId(Long adminId);
}
