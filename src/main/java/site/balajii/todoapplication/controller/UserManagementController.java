package site.balajii.todoapplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import site.balajii.todoapplication.dto.ReqRes;
import site.balajii.todoapplication.models.UserModel;
import site.balajii.todoapplication.service.UserModelManagementService;

@RestController
public class UserManagementController {

    @Autowired
    private UserModelManagementService userModelManagementService;

    @GetMapping("/auth/hello")
    public String hello(){
        return "Hello";
    }

    @PostMapping("/auth/register")
    public ResponseEntity<ReqRes> register(@RequestBody ReqRes req){
        System.out.println("Coming Inside Controller");
        return ResponseEntity.ok(userModelManagementService.register(req));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<ReqRes> login(@RequestBody ReqRes req){
        return ResponseEntity.ok(userModelManagementService.login(req));
    }

    @GetMapping("/admin/getAllUsers")
    public ResponseEntity<ReqRes> getAllUsers(){
        return ResponseEntity.ok(userModelManagementService.getAllUsers());
    }

    @GetMapping("/admin/getUserById/{id}")
    public ResponseEntity<ReqRes> getUserById(@PathVariable Integer id){
        return ResponseEntity.ok(userModelManagementService.getUsersById(id));
    }

    @PutMapping("/admin/update/{id}")
    public ResponseEntity<ReqRes> updateId(@PathVariable Integer id, @RequestBody UserModel req){
        return ResponseEntity.ok(userModelManagementService.updateUser(id, req));
    }

    @GetMapping("/adminuser/get-profile/{id}")
    public ResponseEntity<ReqRes> getMyProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        ReqRes res = userModelManagementService.getMyInfo(email);
        return ResponseEntity.status(res.getStatusCode()).body(res);
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<ReqRes> delete(@PathVariable Integer id){
        return ResponseEntity.ok(userModelManagementService.deleteUser(id));
    }
}
