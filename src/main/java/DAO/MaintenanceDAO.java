package DAO;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ws.rs.core.MediaType;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jersey.api.client.WebResource;

import pojo.Maintenance;

public class MaintenanceDAO extends DAO{

	public List<Maintenance> getAllMaintenances() {
        try {
            String response = getResource()
                .path("maintenances")
                .accept(MediaType.APPLICATION_JSON)
                .get(String.class);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, new TypeReference<List<Maintenance>>() {});

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
	public List<Maintenance> getMaintenancesForWorker(int idOuvrier) {
        try {
            String response = getResource()
                .path("maintenances/worker/"+ idOuvrier)
                .accept(MediaType.APPLICATION_JSON)
                .get(String.class);

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, new TypeReference<List<Maintenance>>() {});

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
	
	public boolean updateMaintenance(int maintenanceId, String rapport, int duration) {
        try {
            

            
            WebResource resource = getResource()
                .path("maintenances/update")
                .queryParam("id", String.valueOf(maintenanceId))
                .queryParam("rapport", rapport)
                .queryParam("duration",String.valueOf(duration) );
                

            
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
	public boolean addMaintenance(Date D, int MachineID, List<Integer> workersIds, int manager) {
        try {
            System.out.println("----------------------------------------------------");
            System.out.println("Dans addMaintenance dans client maintenance dao");
            System.out.println("Machine ID : " + MachineID + " Date : " + D + " Liste des Ouvriers : " + workersIds + " Manager : " + manager);
            System.out.println("----------------------------------------------------");

            
            WebResource resource = getResource()
                .path("maintenances/addMaintenance")
                .queryParam("machineId", String.valueOf(MachineID))
                .queryParam("date", new SimpleDateFormat("yyyy-MM-dd").format(D))
                .queryParam("managerId", String.valueOf(manager));

            
            for (Integer workerId : workersIds) {
                resource = resource.queryParam("workerId", String.valueOf(workerId));
            }

            
            String response = resource
                .accept(MediaType.APPLICATION_JSON)
                .post(String.class);

           
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response, Boolean.class);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
	public List<Maintenance> GetMaintenanceByUserID(int userID) {
        List<Maintenance> maintenances = new ArrayList<>();
        try {
            
            WebResource resource = getResource()
                .path("maintenances/getMaintenanceByUserID") 
                .queryParam("userId", String.valueOf(userID));

            
            String response = resource
                .accept(MediaType.APPLICATION_JSON)
                .get(String.class);

            
            ObjectMapper mapper = new ObjectMapper();
            maintenances = mapper.readValue(response, new TypeReference<List<Maintenance>>(){});

        } catch (Exception e) {
            e.printStackTrace();
        }
        return maintenances;
    }
	public boolean updateStatus(int maintenanceId, String status) {
        try {
            System.out.println("----------------------------------------------------");
            System.out.println("Dans updateStatus dans MaintenanceDAO");
            System.out.println("Maintenance ID : " + maintenanceId + " | Status : " + status);
            System.out.println("----------------------------------------------------");

            
            WebResource resource = getResource()
                .path("maintenances/updateStatus")
                .queryParam("maintenanceId", String.valueOf(maintenanceId))
                .queryParam("status", status);

            
            String response = resource
                .accept(MediaType.APPLICATION_JSON)
                .post(String.class);

            
            ObjectMapper mapper = new ObjectMapper();
            Boolean result = mapper.readValue(response, Boolean.class);

            System.out.println("Réponse du serveur : " + result);
            return result;

        } catch (Exception e) {
            System.err.println("Erreur lors de la mise à jour du status de la maintenance :");
            e.printStackTrace();
            return false;
        }
    }
}
