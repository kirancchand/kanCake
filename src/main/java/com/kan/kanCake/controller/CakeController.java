package com.kan.kanCake.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


import com.kan.kanCake.service.CakeService;
import com.kan.kanCake.vo.CakeRequest;
import com.kan.kanCake.vo.CategoryRequest;
import com.kan.kanCake.vo.Response;

@CrossOrigin
@RestController
@RequestMapping("/cake")
public class CakeController {

	@Autowired
	private CakeService cakeService;

	@RequestMapping("/index")
	@ResponseBody
	public String index() {
		return "index";
	}

	@RequestMapping("/register")
	public Response register(@RequestBody Map<String, Object> requestBody) {
		return cakeService.register(requestBody);
	}

	@RequestMapping("/login")
	public Response login(@RequestBody Map<String, Object> requestBody) {
		return cakeService.login(requestBody);
	}

//   @RequestMapping("/cakecategories")
//   public Response cakeCategories(@RequestBody  List<Map<String, Object>> requestBody){
//	    return cakeService.cakeCategories(requestBody);
	@RequestMapping("/addCategory")
	public Response addCategory(@RequestBody CategoryRequest category) {
		return cakeService.addCategory(category);
	}

	@RequestMapping("/getAllCategory")
	public Response getAllCategory() {
		return cakeService.getAllCategory();
	}

	@RequestMapping("/getCategoryById/{cake_category_id}")
	@ResponseBody
	public Response getCategoryById(@PathVariable("cake_category_id") int cake_category_id) {
		return cakeService.getCategoryById(cake_category_id);
	}
	 @PutMapping("/updateCategory/{cake_category_id}")
	   @ResponseBody
	   public Response updateCategory(@RequestBody CategoryRequest cake_category ,@PathVariable("cake_category_id") int cake_category_id)
	   {
		   
	       return cakeService.updateCategory(cake_category,cake_category_id);
	   }
	 @PostMapping("/addCake")
	   public Response addCake(@RequestBody CakeRequest cakerequest)
	   {
	       return cakeService.saveCake(cakerequest);
	   }
	   
	   
	   @PutMapping("/updateCake/{cake_id}")
	   @ResponseBody
	   public Response updateCake(@RequestBody CakeRequest cakerequest,@PathVariable("cake_id") int cake_id)
	   {
	       return cakeService.updateCake(cakerequest,cake_id);
	   }
	   
	   @DeleteMapping("/deleteCake/{cake_id}")
	   
	   public Response deleteCake(@PathVariable("cake_id") int cake_id)
	   {
	       return cakeService.deleteCake(cake_id);
	   }
	   
	
	   @RequestMapping("/getAllCake")
	   public Response getAllCake()
	   {
	       return cakeService.getAllCake();
	   }
	   
	   
	   @RequestMapping("/getCakeByCategoryId/{cake_category_id}")
	  
	   public Response getCakeByCategory(@PathVariable("cake_category_id") int cake_category_id)
	   {
		   return cakeService.getCakeByCategoryId(cake_category_id);
	   }
	   @RequestMapping("/getCakeByCakeId/{cake_id}")
	
	   public Response getCakeByCakeId(@PathVariable("cake_id") int cake_id)
	   {
		   return cakeService.getCakeByCakeId(cake_id);
	   }
	@RequestMapping("/splashscreen")
	public Response cakeSplashScreen(@RequestBody List<Map<String, Object>> requestBody) {
		return cakeService.cakeSplashScreen(requestBody);
	}

	@RequestMapping("/cakeByCategory")
	public Response cakeByCategory(@RequestBody List<Map<String, Object>> requestBody) {
		return cakeService.cakeByCategory(requestBody);
	}

//	@RequestMapping("/cakeDetails")
//	public Response cakeDetails(@RequestBody Map<String, Object> requestBody) {
//		return cakeService.cakeDetails(requestBody);
//	}
//
//	@RequestMapping("/comments")
//	public Response comments(@RequestBody List<Map<String, Object>> requestBody) {
//		return cakeService.comments(requestBody);
//	}
//
//	@RequestMapping("/addContactRequest")
//	public Response addContactRequest(@RequestBody Map<String, Object> requestBody) {
//		return cakeService.addContactRequest(requestBody);
//	}
//
//	@RequestMapping("/getAllUsers")
//	public Response getAllUsers() {
//		return cakeService.getAllUsers();
//	}

}
