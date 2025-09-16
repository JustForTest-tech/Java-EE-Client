package DAO;

import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.core.MediaType;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jersey.api.client.WebResource;

import pojo.Maintenance;
import pojo.Zone;

public class UserDAO extends DAO{

	public int validateUser(String matricule, String password) {
	    try {
	        System.out.println("----------------------------------------------------");
	        System.out.println("Dans UserDAO.validateUser");
	        System.out.println("Matricule : " + matricule + " | Password : " + password);
	        System.out.println("----------------------------------------------------");

	        
	        WebResource resource = getResource()
	            .path("user/validate")
	            .queryParam("matricule", matricule)
	            .queryParam("password", password);

	        
	        String response = resource
	            .accept(MediaType.APPLICATION_JSON)
	            .get(String.class);

	        
	        System.out.println("Réponse brute du serveur : " + response);

	        
	        if (response == null || response.trim().isEmpty()) {
	            System.out.println("Réponse vide ou null reçue du serveur");
	            return -1;
	        }

	        
	        ObjectMapper mapper = new ObjectMapper();
	        
	        try {
	            
	            return mapper.readValue(response, Integer.class);
	        } catch (Exception e) {
	            
	            JsonNode jsonNode = mapper.readTree(response);
	            
	            
	            JsonNode userTypeNode = jsonNode.get("userType");
	            if (userTypeNode != null) {
	                return userTypeNode.asInt();
	            } else {
	                System.out.println("La propriété 'userType' n'existe pas dans la réponse JSON");
	                return -1;
	            }
	        }

	    } catch (Exception e) {
	        System.out.println("Erreur lors de la validation de l'utilisateur : " + e.getMessage());
	        e.printStackTrace();
	        return -1;
	    }
	}
	
	public int getUserByMatricule(int type,String matricule) {
        try {
            String response = getResource()
                .path("user/user/"+ type +"/"+ matricule)
                .accept(MediaType.APPLICATION_JSON)
                .get(String.class);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, Integer.class);

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
    
}
