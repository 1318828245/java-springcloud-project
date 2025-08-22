package com.msj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.msj.model.acl.Permission;

import java.util.List;

public interface PermissionService extends IService<Permission> {

    List<Permission> queryAllPermission();

    boolean  removeChildById(Long id);

    List<Permission> findPermissionByRoleId(Long roleId);

    void doAssign(Long roleId, Long[] permissionId);
}
