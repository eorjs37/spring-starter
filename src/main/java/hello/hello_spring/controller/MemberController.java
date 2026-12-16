package hello.hello_spring.controller;


import hello.hello_spring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class MemberController {
    private final UserService userService;

    @Autowired
    public MemberController(UserService userService){
        this.userService = userService;
    }

}
