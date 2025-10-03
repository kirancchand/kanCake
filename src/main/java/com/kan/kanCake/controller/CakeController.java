package com.kan.kanCake.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.kan.kanCake.service.CakeService;
import com.kan.kanCake.vo.CakeRequest;
import com.kan.kanCake.vo.CakeWithComments;
import com.kan.kanCake.vo.CartRequest_table;
import com.kan.kanCake.vo.CategoryRequest;
import com.kan.kanCake.vo.CommentsRequest;
import com.kan.kanCake.vo.CustomerQueryRequest;
import com.kan.kanCake.vo.LoginDetails;
import com.kan.kanCake.vo.OrderRequest;
import com.kan.kanCake.vo.PlaceOrderRequest;
import com.kan.kanCake.vo.ProfileChangeRequest;
import com.kan.kanCake.vo.RegisterUserRequest;
import com.kan.kanCake.vo.Response;
import com.kan.kanCake.vo.SearchRequest;
import com.kan.kanCake.vo.SplashImageRequest;

@RestController
@RequestMapping("/cake")
@CrossOrigin(origins = { "http://localhost:3000", "http://localhost:3001" })
public class CakeController {

	@Autowired
	private CakeService cakeService;

	@RequestMapping("/index")
	@ResponseBody
	public String index() {
		return "index";
	}

	@RequestMapping("/registerUser")
	public Response registerUser(@RequestBody RegisterUserRequest registerRequest) {
		return cakeService.registerUser(registerRequest);
	}

	@RequestMapping("/getUserByUserId/{user_id}")
	public Response getUserByUserId(@PathVariable("user_id") int user_id) {
		return cakeService.getUserByUserId(user_id);
	}

	@RequestMapping("/getAllUsers")
	public Response getAllUsers(@RequestBody SearchRequest searchRequest) {
		return cakeService.getAllUsers(searchRequest);
	}

	@RequestMapping("/updateProfileByUserId/{user_id}")
	public Response updateProfileByUserId(@RequestBody ProfileChangeRequest profileRequest,
			@PathVariable("user_id") int user_id) {
		return cakeService.updateProfileByUserId(profileRequest, user_id);
	}

	@RequestMapping("/checkLogin")
	public Response checkLogin(@RequestBody LoginDetails loginDetails) {
		return cakeService.checkLogin(loginDetails);
	}

	@RequestMapping("/addCategory")
	public Response addCategory(@RequestBody CategoryRequest category) {
		return cakeService.addCategory(category);
	}

	@PutMapping("/updateCategory/{cake_category_id}")
	@ResponseBody
	public Response updateCategory(@RequestBody CategoryRequest category,
			@PathVariable("cake_category_id") int cake_category_id) {

		return cakeService.updateCategory(category, cake_category_id);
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

	@PostMapping("/addCake")
	public Response addCake(@RequestBody CakeRequest cakerequest) {
		return cakeService.saveCake(cakerequest);
	}

	@PutMapping("/updateCake/{cake_id}")
	@ResponseBody
	public Response updateCake(@RequestBody CakeRequest cakerequest, @PathVariable("cake_id") int cake_id) {
		return cakeService.updateCake(cakerequest, cake_id);
	}

	@DeleteMapping("/deleteCake/{cake_id}")

	public Response deleteCake(@PathVariable("cake_id") int cake_id) {
		return cakeService.deleteCake(cake_id);
	}

	@PostMapping("/getAllCake")
	public Response getAllCake(@RequestBody SearchRequest searchRequest) {
		return cakeService.getAllCake(searchRequest);
	}

	@RequestMapping("/getCakeByCategoryId/{cake_category_id}")

	public Response getCakeByCategory(@PathVariable("cake_category_id") int cake_category_id) {
		return cakeService.getCakeByCategoryId(cake_category_id);
	}

	@RequestMapping("/getCakeByCakeId/{cake_id}")
	public Response getCakeByCakeId(@PathVariable("cake_id") int cake_id) {
		return cakeService.getCakeByCakeId(cake_id);
	}

	@RequestMapping("/addComments")
	public Response addComments(@RequestBody CommentsRequest commentsrequest) {
		return cakeService.addComments(commentsrequest);
	}

	@RequestMapping("/getAllComments")
	public Response getAllComments(@RequestBody SearchRequest searchRequest) {
		return cakeService.getAllComments(searchRequest);
	}

	@RequestMapping("/getCakeWithCommentsByCakeId/{cake_id}")
	public Response getCakeWithCommentsByCakeId(@PathVariable("cake_id") int cake_id) {
		Response response = cakeService.getCakeWithCommentsByCakeId(cake_id);

		return response;
	}

	@PostMapping("/addToCart")
	public Response addToCart(@RequestBody CartRequest_table cartrequest) {
		return cakeService.addToCart(cartrequest);
	}

	@DeleteMapping("/deleteFromCart/{cart_id}")
	public Response deleteFromCart(@PathVariable("cart_id") int cart_id) {
		return cakeService.deleteFromCart(cart_id);
	}

	@RequestMapping("/countOfCart/{f_user_id}")
	public Response countOfCart(@PathVariable("f_user_id") int f_user_id) {
		return cakeService.countOfCart(f_user_id);
	}

	@GetMapping("/getcakeCartView/{f_user_id}")
	public Response getCakeCartView(@PathVariable("f_user_id") int f_user_id) {
		return cakeService.getCakeCartView(f_user_id);
	}

	@PostMapping("/placeOrder")
	public Response placeOrder(@RequestBody PlaceOrderRequest request) {
		return cakeService.placeOrder(request);
	}

	@RequestMapping("/getAllOrders")
	public Response getAllOrders(@RequestBody SearchRequest searchRequest) {
		return cakeService.getAllOrders(searchRequest);

	}

	@GetMapping("/orderHistoryByUserId/{user_id}")
	public Response orderHistoryByUserId(@PathVariable("user_id") int user_id) {
		return cakeService.orderHistoryByUserId(user_id);
	}

	@GetMapping("/getOrderDetailsByOrderId/{order_id}")
	public Response getOrderDetailsByOrderId(@PathVariable("order_id") String order_id) {
		return cakeService.getOrderDetailsByOrderId(order_id);
	}

	@RequestMapping("/addSplashImage")
	public Response addSplashImage(@RequestBody SplashImageRequest splashImageRequest) {
		return cakeService.addSplashImage(splashImageRequest);
	}

	@RequestMapping("/getAllSplashImages")
	public Response getAllSplashImages() {
		return cakeService.getAllSplashImages();
	}

	@RequestMapping("/addCustomerQuery")
	public Response addCustomerQuery(@RequestBody CustomerQueryRequest customerQueryRequest) {
		return cakeService.addCustomerQuery(customerQueryRequest);
	}

	@RequestMapping("/getAllCustomerQuery")
	public Response getAllCustomerQuery(@RequestBody SearchRequest searchRequest) {
		return cakeService.getAllCustomerQuery(searchRequest);
	}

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
