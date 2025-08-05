package com.kan.kanCake.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.kan.kanCake.service.CakeService;
import com.kan.kanCake.vo.Response;

@CrossOrigin
@RestController
@RequestMapping("/cake")
public class CakeController {
	
	@Autowired
	private CakeService cakeService;
	
   @RequestMapping("/index")
   @ResponseBody
   public String index(){
	    return "index";
   }
   
   @RequestMapping("/register")
   public Response register(@RequestBody Map<String, Object> requestBody){
	    return cakeService.register(requestBody);
   }
   
   @RequestMapping("/login")
   public Response login(@RequestBody Map<String, Object> requestBody){
	    return cakeService.login(requestBody);
   }
  
   
   @RequestMapping("/cakecategories")
   public Response cakeCategories(@RequestBody  List<Map<String, Object>> requestBody){
	    return cakeService.cakeCategories(requestBody);
   }
   
   @RequestMapping("/splashscreen")
   public Response cakeSplashScreen(@RequestBody  List<Map<String, Object>> requestBody){
	    return cakeService.cakeSplashScreen(requestBody);
   }
   
   @RequestMapping("/cakeByCategory")
   public Response cakeByCategory(@RequestBody  List<Map<String, Object>> requestBody){
	    return cakeService.cakeByCategory(requestBody);
   }
   
   @RequestMapping("/cakeDetails")
   public Response cakeDetails(@RequestBody   Map<String, Object> requestBody){
	    return cakeService.cakeDetails(requestBody);
   }
   
   @RequestMapping("/comments")
   public Response comments(@RequestBody  List<Map<String, Object>> requestBody){
	    return cakeService.comments(requestBody);
   }
   
   @RequestMapping("/addContactRequest")
   public Response addContactRequest(@RequestBody  Map<String, Object> requestBody){
	    return cakeService.addContactRequest(requestBody);
   }
   
   
   @RequestMapping("/getAllUsers")
   public Response getAllUsers(){
	    return cakeService.getAllUsers();
   }
	

}
