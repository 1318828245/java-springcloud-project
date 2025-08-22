package com.msj.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.msj.common.helper.PermissionHelper;
import com.msj.common.helper.PermissionHelper2;
import com.msj.mapper.PermissionMapper;
import com.msj.model.acl.Permission;
import com.msj.model.acl.RolePermission;
import com.msj.service.PermissionService;
import com.msj.service.RolePermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements PermissionService {

    @Autowired
    private RolePermissionService rolePermissionService;

    @Override
    public List<Permission> queryAllPermission() {
        //获取全部权限数据
        List<Permission> allPermissionList = baseMapper.selectList(new QueryWrapper<Permission>().orderByAsc("CAST(id AS SIGNED)"));

        //把权限数据构建成树形结构数据
        List<Permission> result = PermissionHelper2.build(allPermissionList);
        return result;
    }

    //递归删除菜单
    @Override
    public boolean removeChildById(Long id) {
        List<Long> idList = new ArrayList<>();
        this.selectChildListById(id, idList);
        idList.add(id);
        baseMapper.deleteBatchIds(idList);
        return true;
    }

    @Override
    public List<Permission> findPermissionByRoleId(Long roleId) {
        //1 查询所有菜单- 添加条件 status=1
        LambdaQueryWrapper<Permission> wrapperPermission = new LambdaQueryWrapper<>();
        wrapperPermission.eq(Permission::getStatus,1);
        List<Permission> allPermissionList = baseMapper.selectList(wrapperPermission);

        //2 根据角色id roleId查询 角色菜单关系表里面 角色id对应所有的菜单id
        LambdaQueryWrapper<RolePermission> wrapperRolePermission = new LambdaQueryWrapper<>();
        wrapperRolePermission.eq(RolePermission::getRoleId,roleId);
        List<RolePermission> RolePermissionList = rolePermissionService.list(wrapperRolePermission);

        //3 根据获取菜单id，获取对应菜单对象
        List<Long> PermissionIdList = RolePermissionList.stream().map(RolePermission::getPermissionId).collect(Collectors.toList());

        //3.1 拿着菜单id 和所有菜单集合里面id进行比较，如果相同封装
        allPermissionList.stream().forEach(item -> {
            if(PermissionIdList.contains(item.getId())) {
                item.setSelect(true);
            } else {
                item.setSelect(false);
            }
        });

        //4 返回规定树形显示格式菜单列表
        List<Permission> PermissionList = PermissionHelper2.build(allPermissionList);
        return PermissionList;
    }

    @Override
    public void doAssign(Long roleId, Long[] permissionId) {
        //1 根据角色id 删除菜单角色表 分配数据
        LambdaQueryWrapper<RolePermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RolePermission::getRoleId,roleId);
        rolePermissionService.remove(wrapper);


        for(Long id: permissionId) {
            if(StringUtils.isEmpty(id)) {
                continue;
            }
            RolePermission rolePermission = new RolePermission();
            rolePermission.setPermissionId(id);
            rolePermission.setRoleId(roleId);
            rolePermissionService.save(rolePermission);
        }
    }

    /**
     *	递归获取子节点
     * @param id
     * @param idList
     */
    private void selectChildListById(Long id, List<Long> idList) {
        List<Permission> childList = baseMapper.selectList(new QueryWrapper<Permission>().eq("pid", id).select("id"));
        childList.stream().forEach(item -> {
            idList.add(item.getId());
            this.selectChildListById(item.getId(), idList);
        });
    }
}
