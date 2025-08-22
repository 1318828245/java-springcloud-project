package com.msj.controller;

import com.msj.common.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/acl/index")
//@CrossOrigin
@Api(tags = "index接口")
public class IndexController {
    @PostMapping("/login")
    @ApiOperation("登录接口")
    public Result login() {
        Map<String,String> map = new HashMap<>();
        map.put("token", "admin-token");
        return Result.ok(map);
    }

    /**
     * 2 获取用户信息
     */
    @GetMapping("info")
    @ApiOperation("获取用户信息接口")
    public Result info(){
        Map<String,Object> map = new HashMap<>();
        map.put("name","atguigu");
        map.put("avatar","https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif");
        return Result.ok(map);
    }


    /**
     * 3 退出
     */
    @PostMapping("logout")
    @ApiOperation("退出接口")
    public Result logout(){
        return Result.ok();
    }
}
