package com.msj.common.helper;

import com.msj.model.acl.Permission;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PermissionHelper2 {


    private static Permission buildChild(Permission node, List<Permission> treeNodes) {
        node.setChildren(new ArrayList<Permission>());
        for(Permission tr: treeNodes){
            if(Objects.equals(tr.getPid(), node.getId())){
                int level = node.getLevel() + 1;
                tr.setLevel(level);
                if(node.getChildren() == null){
                    node.setChildren(new ArrayList<>());
                }
                node.getChildren().add(buildChild(tr, treeNodes));
            }
        }
        return node;
    }

    public static List<Permission> build(List<Permission> treeNodes) {
        List<Permission> result = new ArrayList<>();

        for(Permission node: treeNodes){
            if(node.getPid() == 0) {
                node.setLevel(1);
                result.add(buildChild(node,treeNodes));
            }
        }


        return result;
    }
}
