package com.kan.kanCake.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;


import com.kan.kanCake.dao.MyDao;
import com.kan.kanCake.vo.TestUser;
import com.kan.kanCake.vo.Cake;
import com.kan.kanCake.vo.CakeCategory;
import com.kan.kanCake.vo.CakeRequest;
import com.kan.kanCake.vo.CategoryRequest;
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
	
//	public Response cakeCategories(@RequestBody List<Map<String, Object>> requestBody)
//    {
////        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
//        Response response = new Response();
//        response.setMessage("Successfully!!");
//        response.setStatus(200);
//        response.setData(requestBody);
//        return response;
//   }
	public Response addCategory(CategoryRequest category)
    {
//        mydao.queryNameForUpdate("book.add",new Object[] {bookrequest.getBook_name(),bookrequest.getBook_author(),bookrequest.getBook_description(),bookrequest.getBook_price(),bookrequest.getBook_qty(),bookrequest.getBook_rating(),bookrequest.getBook_status().getValue(),bookrequest.getBook_for().getValue(),bookrequest.getBranch().getValue(),bookrequest.getF_product_image_id(),bookrequest.getBook_type().getValue(),bookrequest.getLanguage().getValue(),bookrequest.getBookowneruser().getValue(),bookrequest.getBook_service_status().getValue(),bookrequest.getBook_category().getValue()});
		 mydao.queryNameForUpdate("cake.addCategory",new Object[] {category.getCake_category()});
		Response response = new Response();
        response.setMessage("Successfully!!");
        response.setStatus(200);
        response.setData(category);
        return response;
   }
	public Response updateCategory(CategoryRequest category,@PathVariable("cake_category_id") int cake_category_id)
    {
        mydao.queryNameForUpdate("cake.updateCategory",new Object[] {category.cake_category,cake_category_id});
        Response response = new Response();
        response.setMessage("Updated Successfully!!");
        response.setStatus(200);
        response.setData(category);
        return response;
   }
	public Response getAllCategory()
    {
		List<CakeCategory> allCakeCategory=mydao.findAll("cake.allCategory",CakeCategory.class);
        Response response = new Response();
        response.setMessage("Listed Successfully!!");
        response.setStatus(200);
        response.setData(allCakeCategory);
        return response;
   }
	public Response getCategoryById(@PathVariable("cake_category_id") int cake_category_id)
    {
		 Object myObject=mydao.findById("cake.getByCategoryId",new Object[]{cake_category_id},CakeCategory.class);
		 Response response = new Response();
		 response.setMessage("Listed Successfully!!");
		 response.setStatus(200);
		 response.setData(myObject);
		 return response;
    }
	public Response saveCake(@RequestBody CakeRequest cakerequest)
    {
        mydao.queryNameForUpdate("cake.add",new Object[] {cakerequest.getCake_name(),cakerequest.getCake_details(),cakerequest.getCake_price(),cakerequest.getCake_qty(),cakerequest.getF_cake_category_id()});
        Response response = new Response();
        response.setMessage("Added Successfully!!");
        response.setStatus(200);
        response.setData(cakerequest);
        return response;
   }
	public Response updateCake(@RequestBody CakeRequest cakerequest,@PathVariable("cake_id") int cake_id)
    {
        mydao.queryNameForUpdate("cake.update",new Object[] {cakerequest.getCake_name(),cakerequest.getCake_details(),cakerequest.getCake_price(),cakerequest.getCake_qty(),cakerequest.getF_cake_category_id(),cake_id});
        Response response = new Response();
        response.setMessage("Updated Successfully!!");
        response.setStatus(200);
        response.setData(cakerequest);
        return response;
   }
	public Response deleteCake(int cake_id)
    {
        mydao.queryNameForUpdate("cake.delete",new Object[]{cake_id});
        Response response = new Response();
        response.setMessage("Deleted Successfully!!");
        response.setStatus(200);
        return response;
   }
	
	public Response getAllCake()
    {
		List<Cake> allCake=mydao.findAll("cake.all",Cake.class);
        Response response = new Response();
        response.setMessage("Listed Successfully!!");
        response.setStatus(200);
        response.setData(allCake);
        return response;
   }
	
	public Response getCakeByCategoryId(int cake_category_id)
    {
		 List<Cake> allCake=mydao.findListById("cake.getCakeByCategoryId",new Object[]{cake_category_id},Cake.class);
		 Response response = new Response();
		 response.setMessage("Listed Successfully!!");
		 response.setStatus(200);
		 response.setData(allCake);
		 return response;
   }	

	public Response getCakeByCakeId(int cake_id)
    {
		 Object myObject=mydao.findById("cake.getCakeByCakeId",new Object[]{cake_id},Cake.class);
		 Response response = new Response();
		 response.setMessage("Listed Successfully!!");
		 response.setStatus(200);
		 response.setData(myObject);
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
