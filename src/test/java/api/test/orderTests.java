package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userEndpoints;
import api.payload.ordersPOJO;
import io.restassured.response.Response;

public class orderTests {
	
	Faker faker=new Faker();
	ordersPOJO userPayload=new ordersPOJO();
	
	@BeforeMethod
	public void dataSetup()
	{
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setPetID(faker.idNumber().hashCode());
		userPayload.setQuality(faker.idNumber().hashCode());
		userPayload.setShipDate(faker.date().toString());
		userPayload.setStatus("Placed");
		userPayload.setComlpete(true);
	}
	@Test(priority=1)
	public void postOrder()

	{
		Response response=userEndpoints.placeOrder(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(),"application/json");
	}
	@Test(priority=2)
	public void getOrder()
	{
		Response response=userEndpoints.getOrder(userPayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		Assert.assertEquals(response.getContentType(),"application/json");
	}
	@Test(priority=3)
	public void deleteOrder()
	{
		Response response=userEndpoints.deleteOrder(userPayload.getId());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(),"application/json");
	}
}
