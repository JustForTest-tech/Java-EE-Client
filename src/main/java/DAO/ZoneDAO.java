// ZoneDAO.java
package DAO;

import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.core.MediaType;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import pojo.Zone;

public class ZoneDAO extends DAO{
	
    public List<Zone> getAllZones() {
        try {
            String response = getResource()
                .path("zones")
                .accept(MediaType.APPLICATION_JSON)
                .get(String.class);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, new TypeReference<List<Zone>>() {});

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}