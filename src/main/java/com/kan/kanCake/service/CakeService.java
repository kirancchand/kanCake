package com.kan.kanCake.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.kan.kanCake.dao.MyDao;
import com.kan.kanCake.vo.TestUser;
import com.kan.kanCake.vo.Response;



@Service
public class CakeService {
	@Autowired
    private MyDao mydao;

	
	public Response register(@RequestBody Map<String, Object> requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Registered Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	public Response login(@RequestBody Map<String, Object>  requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Logged in Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	public Response cakeCategories(@RequestBody List<Map<String, Object>> requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	public Response cakeSplashScreen(@RequestBody List<Map<String, Object>> requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	public Response cakeByCategory(@RequestBody List<Map<String, Object>> requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	public Response cakeDetails(@RequestBody  Map<String, Object> requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	public Response comments(@RequestBody List<Map<String, Object>> requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	public Response addContactRequest(@RequestBody Map<String, Object> requestBody)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
        Response response = new Response();
        response.setMessage("Successfully!!");
        response.setStatus(200);
        response.setData(requestBody);
        return response;
   }
	
	
	public Response getAllUsers()
    {
		List<TestUser> allTestUser=mydao.findAll("cake.getAllUser",TestUser.class);
        Response response = new Response();
        response.setMessage("Listed Successfully!!");
        response.setStatus(200);
        response.setData(allTestUser);
        return response;
   }
	
	

}
