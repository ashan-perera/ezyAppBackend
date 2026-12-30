package lk.jobs.controller;


import lk.jobs.dto.response.UserLoginResponse;
import lk.jobs.service.UserLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("UserLogin")
@RestController
@CrossOrigin
public class UserLoginController {

    @Autowired
    private UserLoginService userLoginService;

    @GetMapping("{un}/{pw}")
    public ResponseEntity<UserLoginResponse> getById(@PathVariable("un")  String un, @PathVariable("pw")  String pw){
        UserLoginResponse get = userLoginService.getById(un,pw);

        if(get==null){

            return  ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }


    @GetMapping()
    public ResponseEntity<List<UserLoginResponse>> getAll(){
        List<UserLoginResponse> getall = userLoginService.getAll();
        return ResponseEntity.ok(getall);
    }


}