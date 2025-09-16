package DAO;
import java.sql.*;


import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.core.MediaType;

import com.fasterxml.jackson.databind.ObjectMapper;


import pojo.Site;



public class SiteDAO extends DAO{

	public Site getSiteCity(int userType) {
        try {
            String response = getResource()
                .path("site/SiteByUserType/" + userType)
                .accept(MediaType.APPLICATION_JSON)
                .get(String.class);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, Site.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


}

