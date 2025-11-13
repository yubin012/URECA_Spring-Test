package com.springtest.hello.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController // API 반환용 컨트롤러
@RequestMapping("/api/v1/get-api")
public class GetController {
    // http://localhost:8000/api/v1/get-api/hello
    @RequestMapping(value="/hello", method = RequestMethod.GET)
    public String getHello() { // Get 요청이 들어오면 실행되는 메서드
        return "Hello World"; // 반환타입이 String 이므로 응답바디에 "Hello World" 라는 문자열 그대로 내려감
    }

    @GetMapping("/name")
    public String getName() {
        return "Flature";
    }

    @GetMapping("/variable1/{variable}")
    public String getVariable1(@PathVariable String variable){
        return variable;
    }

    @GetMapping("/variable2/{variable}")
    public String getVariable2(@PathVariable("variable") String var){
        return var;
    }

    @GetMapping("/request1")
    public String getRequestParam(
        @RequestParam String name,
        @RequestParam String email,
        @RequestParam String organization
    ){
        return name + " "+ email + " " + organization;
    }


    @GetMapping("/request2")
    public String getRequestParam2(@RequestParam Map<String,String> param){
        StringBuilder sb = new StringBuilder();

        param.forEach((key,value)-> sb.append(key).append(" : ").append(value).append("\n")
        );

        return  sb.toString();
    }
}
