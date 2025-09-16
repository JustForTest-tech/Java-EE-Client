package DAO;

import java.net.URI;
import javax.ws.rs.core.UriBuilder;

import com.sun.jersey.api.client.*;
import com.sun.jersey.api.client.config.*;


public class DAO {

	private WebResource resource;
	public DAO() {
		ClientConfig config = new DefaultClientConfig();
		Client client = Client.create(config);
		resource = client.resource(getBaseURI());
		
	}
	public WebResource getResource() {
		return resource;
	}
	private static URI getBaseURI() {
		return UriBuilder.fromUri("http://localhost:8080/ASQAPI/api").build();
	}
	
}
