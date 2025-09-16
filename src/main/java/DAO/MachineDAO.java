package DAO;

import java.util.*;


import javax.ws.rs.core.MediaType;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jersey.api.client.WebResource;

import enums.MachineType;
import enums.MaintenanceStatus;
import enums.OperatingStatus;
import pojo.*;

public class MachineDAO extends DAO {

    public List<Machine> getAllMachinesWithDetails() {
        try {
            String response = getResource()
                .path("machines")
                .accept(MediaType.APPLICATION_JSON)
                .get(String.class);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, new TypeReference<List<Machine>>() {});

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public boolean ModifyMachine(int machineId, String status, String type, int zoneId) {
        try {
            System.out.println("----------------------------------------------------");
            System.out.println("Dans modify machine dans client machine dao");
            System.out.println(" Machine id : " + machineId + " status : " + status + 
                               " type : " + type + " zoneId : " + zoneId);
            System.out.println("----------------------------------------------------");

            
            WebResource resource = getResource()
                .path("machines/modifyMachine")
                .queryParam("machineId", String.valueOf(machineId))
                .queryParam("status", status)
                .queryParam("type", type)
                .queryParam("zoneId", String.valueOf(zoneId));

            
            String response = resource
                .accept(MediaType.APPLICATION_JSON)
                .put(String.class);

            
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, Boolean.class);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

	public boolean deleteMachine(int machineId) {
	    try {
	    	System.out.println("Dans delete machine dans client "
	    			+ "machine dao : l'id de la machine est " + machineId);
	        String response = getResource()
	            .path("machines/deleteMachine")
	            .queryParam("machineId", String.valueOf(machineId))
	            .accept(MediaType.APPLICATION_JSON)
	            .delete(String.class);
	
	        ObjectMapper mapper = new ObjectMapper();
	        return mapper.readValue(response, Boolean.class);
	
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	public Machine addMachine(OperatingStatus status, MachineType type, Site site, Zone selectedZone) {
	    try {
	        
	        Machine machineRequest = new Machine();
	        machineRequest.setStatus(status);
	        machineRequest.setTypeMachine(type);
	        List<Zone> zones = new ArrayList<>();
	        selectedZone.setSite(site); 
	        System.out.println("l'id de la zone est " + selectedZone.getIdZone());
	        System.out.println(" le site de cette zone est " + selectedZone.getSite().getCity());
	        zones.add(selectedZone);
	        machineRequest.setZones(zones); 

	        
	        ObjectMapper mapper = new ObjectMapper();
	        String machineJson = mapper.writeValueAsString(machineRequest);

	        
	        String response = getResource()
	            .path("machines/addMachine")
	            .type(MediaType.APPLICATION_JSON)
	            .accept(MediaType.APPLICATION_JSON)
	            .post(String.class, machineJson);

	        
	        return mapper.readValue(response, Machine.class);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
	
	public boolean associerMachine(int machineId, int zoneId) {
	    try {
	    	String formData = "machineId=" + machineId + "&zoneId=" + zoneId;

	    	String response = getResource()
	    	    .path("machines/associerMachine")
	    	    .type(MediaType.APPLICATION_FORM_URLENCODED)
	    	    .accept(MediaType.APPLICATION_JSON)
	    	    .put(String.class, formData);
	        
	        ObjectMapper mapper = new ObjectMapper();
	        return mapper.readValue(response, Boolean.class);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	 public List<Machine> MachineZone() {
	        try {
	        	System.out.println("Dans machine zone de machine dao");
	            String response = getResource()
	                .path("machines/machineZone")
	                .accept(MediaType.APPLICATION_JSON)
	                .get(String.class);

	            ObjectMapper mapper = new ObjectMapper();
	            return mapper.readValue(response, new TypeReference<List<Machine>>() {});

	        } catch (Exception e) {
	            e.printStackTrace();
	            return new ArrayList<>();
	        }
	    }
	 
	 
	 public List<Machine> getMachinesMaintenances() {
	        try {
	        	System.out.println("dsna api main mach");
	            String response = getResource()
	                .path("machines/machinesMaintenances")
	                .accept(MediaType.APPLICATION_JSON)
	                .get(String.class);

	            ObjectMapper mapper = new ObjectMapper();
	            return mapper.readValue(response, new TypeReference<List<Machine>>() {});

	        } catch (Exception e) {
	            e.printStackTrace();
	            return new ArrayList<>();
	        }
	    }
}