package com.kan.kanCake.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.kan.kanCake.dao.MyDao;
import com.kan.kanCake.vo.TestUser;
import com.kan.kanCake.vo.Cake;
import com.kan.kanCake.vo.CakeCartView;
import com.kan.kanCake.vo.CakeCategory;
import com.kan.kanCake.vo.CakeRequest;
import com.kan.kanCake.vo.CakeWithComments;
import com.kan.kanCake.vo.CartItems;
import com.kan.kanCake.vo.CartRequest_table;
import com.kan.kanCake.vo.Cart_table;
import com.kan.kanCake.vo.CategoryRequest;
import com.kan.kanCake.vo.Comments;
import com.kan.kanCake.vo.CommentsRequest;
import com.kan.kanCake.vo.CustomerQueryRequest;
import com.kan.kanCake.vo.CustomerQueryResponse;
import com.kan.kanCake.vo.ItemDetails;
import com.kan.kanCake.vo.LoginDetails;
import com.kan.kanCake.vo.OrderDetailsbyOrderId;
import com.kan.kanCake.vo.OrderList;
import com.kan.kanCake.vo.Order_table;
import com.kan.kanCake.vo.OrderRequest;
import com.kan.kanCake.vo.PlaceOrderRequest;
import com.kan.kanCake.vo.ProfileChangeRequest;
import com.kan.kanCake.vo.RegisterUser;
import com.kan.kanCake.vo.RegisterUserRequest;
import com.kan.kanCake.vo.Response;
import com.kan.kanCake.vo.SearchRequest;
import com.kan.kanCake.vo.SplashImageRequest;

@Service
public class CakeService {
	@Autowired
	private MyDao mydao;

	public Response registerUser(RegisterUserRequest registerRequest) {
		Map<String, Object> data = new HashMap<>();
		Long count = mydao.queryNameForObject("cake.checkEmail", new Object[] { registerRequest.getEmail_id() },
				Long.class);
		if (count > 0) {
			data.put("error","email already exists");
			Response response = new Response();
			response.setMessage("Registration Failed");
			response.setStatus(201);
			response.setData(data);
			return response;
		} 
		else {
			mydao.queryForSave("user.registerUser", new Object[] { registerRequest.getFirst_name(),
					registerRequest.getLast_name(), registerRequest.getEmail_id(), registerRequest.getPassword(),registerRequest.getMobile_no(),
					registerRequest.getDate_of_birth(), registerRequest.getGender(), registerRequest.getCity() });
			Response response = new Response();
			response.setMessage("Registered Successfully!");
			response.setStatus(200);
			response.setData(registerRequest);
			return response;
		}

	}

	public Response getUserByUserId(@PathVariable("user_id") int user_id) {
		Object myObject = mydao.findById("user.getUserByUserId", new Object[] { user_id }, RegisterUser.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(myObject);
		return response;
	}

	public Response getAllUsers(SearchRequest searchRequest) {
		List<RegisterUser> allUsers = mydao.findListById("user.getAllUsers",new Object[] {searchRequest.getNumberOfRows(),searchRequest.getStart() },RegisterUser.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		Map<String,Object> data=new HashMap<>();
		data.put("result",allUsers);
		Integer total_count = (Integer) mydao.findValue("cake.totalcountOfUsers", Integer.class);
		data.put("total_count", total_count); 
		response.setData(data);
		return response;
	}  

	public Response updateProfileByUserId(ProfileChangeRequest profileRequest, int user_id) {
		mydao.queryNameForUpdate("user.updateProfileByUserId",
				new Object[] { profileRequest.getFirst_name(), profileRequest.getLast_name(),
						profileRequest.getPassword(), profileRequest.getDate_of_birth(), profileRequest.getGender(),
						profileRequest.getCity(), LocalDateTime.now(), user_id });
	
		Response response = new Response();
		response.setMessage("Updated Successfully!!");
		response.setStatus(200);
		response.setData(profileRequest);
		return response;
	}

//	public Response login(@RequestBody Map<String, Object> requestBody) {
////        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
//		Response response = new Response();
//		response.setMessage("Logged in Successfully!!");
//		response.setStatus(200);
//		response.setData(requestBody);
//		return response;
//	}

	public Response checkLogin(LoginDetails loginDetails) {
		Long count = mydao.queryNameForObject("cake.checkLogin",
				new Object[] { loginDetails.getF_email_id(), loginDetails.getF_password() }, Long.class);
		int login;
		Object myObject = null;
		if (count > 0) {
			login = 200;
			myObject = mydao.findById("cake.registrationdetailsByLogin",
					new Object[] { loginDetails.getF_email_id(), loginDetails.getF_password() }, RegisterUser.class);

		} else {
			login = 201;

		}
		Response response = new Response();
		response.setMessage("Login Successfully");
		response.setStatus(login);
		response.setData(myObject);
		return response;
	}

//	public Response cakeCategories(@RequestBody List<Map<String, Object>> requestBody)
//    {
////        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
//        Response response = new Response();
//        response.setMessage("Successfully!!");
//        response.setStatus(200);
//        response.setData(requestBody);
//        return response;
//   }
	public Response addCategory(CategoryRequest category) {
		mydao.queryForSave("cake.addCategory", new Object[] { category.getCategory_icon(), category.getCategory_name(),
				category.getCategory_subtitle() });
		Response response = new Response();
		response.setMessage("Successfully!!");
		response.setStatus(200);
		response.setData(category);
		return response;
	}

	public Response updateCategory(CategoryRequest category, @PathVariable("cake_category_id") int cake_category_id) {
		mydao.queryNameForUpdate("cake.updateCategory", new Object[] { category.getCategory_icon(),
				category.getCategory_name(), category.getCategory_subtitle(), cake_category_id });
		Response response = new Response();
		response.setMessage("Updated Successfully!!");
		response.setStatus(200);
		response.setData(category);
		return response;
	}

	public Response getAllCategory() {
		List<CakeCategory> allCakeCategory = mydao.findAll("cake.allCategory", CakeCategory.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(allCakeCategory);
		return response;
	}

	public Response getCategoryById(@PathVariable("cake_category_id") int cake_category_id) {
		Object myObject = mydao.findById("cake.getByCategoryId", new Object[] { cake_category_id }, CakeCategory.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(myObject);
		return response;
	}

	public Response saveCake(@RequestBody CakeRequest cakerequest) {
		mydao.queryNameForUpdate("cake.add",
				new Object[] { cakerequest.getCake_image(), cakerequest.getCake_name(), cakerequest.getCake_details(),
						cakerequest.getCake_price(), cakerequest.getCake_qty(), cakerequest.getF_cake_category_id() });
		Response response = new Response();
		response.setMessage("Added Successfully!!");
		response.setStatus(200);
		response.setData(cakerequest);
		return response;
	}

	public Response updateCake(@RequestBody CakeRequest cakerequest, @PathVariable("cake_id") int cake_id) {
		mydao.queryNameForUpdate("cake.update",
				new Object[] { cakerequest.getCake_image(), cakerequest.getCake_name(), cakerequest.getCake_details(),
						cakerequest.getCake_price(), cakerequest.getCake_qty(), cakerequest.getF_cake_category_id(),
						cake_id });
		Response response = new Response();
		response.setMessage("Updated Successfully!!");
		response.setStatus(200);
		response.setData(cakerequest);
		return response;
	}

	public Response deleteCake(int cake_id) {
		mydao.queryNameForUpdate("cake.delete", new Object[] { cake_id });
		Response response = new Response();
		response.setMessage("Deleted Successfully!!");
		response.setStatus(200);
		return response;
	}

//	public Response getAllCake() {
//		List<Cake> allCake = mydao.findAll("cake.all", Cake.class);
//		Response response = new Response();
//		response.setMessage("Listed Successfully!!");
//		response.setStatus(200);
//		response.setData(allCake);
//		return response;
//	}
	public Response getAllCake(SearchRequest searchRequest) {
	    List<Cake> allCake = mydao.findListById("cake.allCakesBySearch",new Object[] {searchRequest.getNumberOfRows(),searchRequest.getStart() },Cake.class);
	    Response response = new Response();
	    response.setMessage("Listed Successfully!!");
	    response.setStatus(200);
	    Map<String,Object> data = new HashMap<>();
	    data.put("result",allCake);
	    Integer total_count = (Integer) mydao.findValue("cake.totalcountOfCake", Integer.class);
	    data.put("total_count",total_count);
	    response.setData(data);
	    return response;
	}
	public Response getCakeByCategoryId(int cake_category_id) {
		List<Cake> allCake = mydao.findListById("cake.getCakeByCategoryId", new Object[] { cake_category_id },
				Cake.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(allCake);
		return response;
	}

	public Response getCakeByCakeId(int cake_id) {

		Object myObject = mydao.findById("cake.getCakeByCakeId", new Object[] { cake_id }, Cake.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(myObject);
		return response;

	}

	public Response addComments(CommentsRequest commentsrequest) {
		mydao.queryForSave("cake.addComments",
				new Object[] { commentsrequest.getF_cake_name(), commentsrequest.getF_cake_id(),
						commentsrequest.getComments(), commentsrequest.getF_user_id(),
						commentsrequest.getF_username() });
		Response response = new Response();
		response.setMessage("Added Successfully!!");
		response.setStatus(200);
		response.setData(commentsrequest);
		return response;
	}

	public Response getAllComments(SearchRequest searchRequest) {
		List<Comments> allComments = mydao.findListById("cake.getAllComments",new Object[] {searchRequest.getNumberOfRows(),searchRequest.getStart()}, Comments.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		Map<String,Object> data= new HashMap<>();
		data.put("result",allComments);
		Integer total_count = (Integer) mydao.findValue("cake.totalcountOfComments", Integer.class);
		response.setData(data);
		return response;
	}
    

	public Response getCakeWithCommentsByCakeId(int cake_id) {
		// Step 1: Get all comments for that cake (with username and cake name)
		List<Comments> comments = (List<Comments>) mydao.findListById("cake.getCakeWithCommentsByCakeId",
				new Object[] { cake_id }, Comments.class);

		// Step 2: Prepare the response
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(comments); // direct array output

		return response;
	}
//		

	public Response addToCart(CartRequest_table cartrequest) {
		mydao.queryForSave("cake.addToCart", new Object[] { cartrequest.getF_user_id(), cartrequest.getF_cake_id(),
				cartrequest.getCake_qty(), LocalDateTime.now() });
		Response response = new Response();
		response.setMessage("Added Successfully!!");
		response.setStatus(200);
		response.setData(cartrequest);
		return response;
	}

	public Response deleteFromCart(int cart_id) {

		mydao.queryNameForUpdate("cake.deleteFromCart", new Object[] { cart_id });
		Response response = new Response();
		response.setMessage("Item removed from cart successfully!");
		response.setStatus(200);
		return response;
	}

	public Response countOfCart(int f_user_id) {
		Integer count = (Integer) mydao.findByIdValue("cake.countOfCart", new Object[] { f_user_id }, Integer.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(count);
		return response;

	}

	public Response getCakeCartView(int f_user_id) {

		// Step 1: Get the joined cart view data
		List<CakeCartView> cartItems = (List<CakeCartView>) mydao.findListById("cake.getCakeCartView",
				new Object[] { f_user_id }, CakeCartView.class);

		// Step 2: Wrap into Response
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(cartItems);

		return response;
	}

	public Response placeOrder(PlaceOrderRequest request) {

		// Step 1: Get Cart Items
		List<CartItems> cartItems = mydao.findListById("cart.getCartByUserId", new Object[] { request.getF_user_id() },
				CartItems.class);

		// Step 2: Calculate totals
		int order_total = 0;
		int total_items = cartItems.size();

		for (CartItems item : cartItems) {
			order_total += item.getCake_price() * item.getCart_qty();
		}

		// Step 3: Generate custom order_id (DDMMYYYYXXXXX)
		String today = LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyyyy"));

		String lastOrderId = mydao.queryNameForObject("order.getLastOrderIdForDate", new Object[] { today + "%" },
				String.class);

		int sequence = 1;
		if (lastOrderId != null) {
			String lastSeqStr = lastOrderId.substring(8); // last 5 digits
			sequence = Integer.parseInt(lastSeqStr) + 1;
		}

		String orderId = today + String.format("%05d", sequence);

		// Step 4: Insert into order_table
		mydao.queryNameForUpdate("order.insertOrder",
				new Object[] { orderId, request.getF_user_id(), total_items, order_total, LocalDateTime.now(),1 });

		// Step 5: Insert into order_transaction
		for (CartItems item : cartItems) {
			mydao.queryNameForUpdate("order.insertOrderTransaction", new Object[] { request.getF_user_id(), orderId,
					item.getF_cake_id(), item.getCake_price(), item.getCart_qty() });
		}

		// Step 6: Clear cart
		mydao.queryNameForUpdate("cart.clearCartByUserId", new Object[] { request.getF_user_id() });

		// Step 7: Response
		Response response = new Response();
		response.setMessage("Order Placed Successfully!!");
		response.setStatus(200);
		response.setData(orderId);
		return response;
	}

	public Response getAllOrders(SearchRequest searchRequest) {
		List<OrderList> allOrders = mydao.findListById("cake.getAllOrders",new Object[] {searchRequest.getNumberOfRows(),searchRequest.getStart()}, OrderList.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		Map<String,Object> data=new HashMap<>();
		data.put("result",allOrders);
		Integer total_count=(Integer) mydao.findValue("cake.totalCountofOrders", Integer.class);
		data.put("total_count",total_count);
		response.setData(data);
		return response;

	}

	public Response orderHistoryByUserId(int user_id) {
		List<OrderList> orderHistoryByUserId = mydao.findListById("cake.orderHistoryByUserId", new Object[] { user_id },
				OrderList.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200); 
		response.setData(orderHistoryByUserId);
		return response;

	}

	public Response getOrderDetailsByOrderId(String order_id) {
		List<ItemDetails> itemdetails = mydao.findListById("cake.itemDetailsByOrderId", new Object[] { order_id },
				ItemDetails.class);
		Object myObject = mydao.findById("cake.orderDetailsByOrderId", new Object[] { order_id },
				OrderDetailsbyOrderId.class);
		OrderDetailsbyOrderId orderDetailsByOrderId = new OrderDetailsbyOrderId();
		orderDetailsByOrderId = (OrderDetailsbyOrderId) myObject;
		orderDetailsByOrderId.setItem_details(itemdetails);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(orderDetailsByOrderId);
		return response;
	}

	public Response addSplashImage(SplashImageRequest splashImageRequest) {
		mydao.queryForSave("cake.addSplashImage",
				new Object[] { splashImageRequest.getImage_name(), splashImageRequest.getImage_url() });
		Response response = new Response();
		response.setMessage("Image added Successfully!!");
		response.setStatus(200);
		response.setData(splashImageRequest);
		return response;
	}

	public Response getAllSplashImages() {
		List<SplashImageRequest> allSplashImages = mydao.findAll("cake.allSplashImages", SplashImageRequest.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		response.setData(allSplashImages);
		return response;
	}

	public Response addCustomerQuery(CustomerQueryRequest customerQueryRequest) {
		mydao.queryForSave("cake.addCustomerQuery", new Object[] {customerQueryRequest.getCustomer_name(),customerQueryRequest.getE_mail(),customerQueryRequest.getMobile_no(),customerQueryRequest.getLocation(),customerQueryRequest.getMessage() });
		Response response = new Response();
		response.setMessage("Added Successfully!!");
		response.setStatus(200);
		response.setData(customerQueryRequest);
        return response;
	}

	public Response getAllCustomerQuery(SearchRequest searchRequest) {
		List<CustomerQueryResponse> allQueries = mydao.findListById("cake.getAllQueries",new Object[] {searchRequest.getNumberOfRows(),searchRequest.getStart()}, CustomerQueryResponse.class);
		Response response = new Response();
		response.setMessage("Listed Successfully!!");
		response.setStatus(200);
		Map<String,Object> data=new HashMap<>();
		data.put("result",allQueries);
		Integer total_count=(Integer) mydao.findValue("cake.totalCountofQueries", Integer.class);
		data.put("total_count",total_count);
		response.setData(data);
		return response;
	}

//	public Response cakeByCategory(@RequestBody List<Map<String, Object>> requestBody) {
////        mydao.queryNameForUpdate( "book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
//		Response response = new Response();
//		response.setMessage("Successfully!!");
//		response.setStatus(200);
//		response.setData(requestBody);
//		return response;
//	}
//
//	public Response cakeDetails(@RequestBody Map<String, Object> requestBody) {
////        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
//		Response response = new Response();
//		response.setMessage("Successfully!!");
//		response.setStatus(200);
//		response.setData(requestBody);
//		return response;
//	}
//
//	public Response comments(@RequestBody List<Map<String, Object>> requestBody) {
////        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
//		Response response = new Response();
//		response.setMessage("Successfully!!");
//		response.setStatus(200);
//		response.setData(requestBody);
//		return response;
//	}
//
//	public Response addContactRequest(@RequestBody Map<String, Object> requestBody) {
////        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
//		Response response = new Response();
//		response.setMessage("Successfully!!");
//		response.setStatus(200);
//		response.setData(requestBody);
//		return response;
//	}
//
//	public Response getAllUsers() {
//		List<TestUser> allTestUser = mydao.findAll("cake.getAllUser", TestUser.class);
//		Response response = new Response();
//		response.setMessage("Listed Successfully!!");
//		response.setStatus(200);
//		response.setData(allTestUser);
//		return response;
//	}

}
