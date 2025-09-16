package pojo;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonBackReference;

import DAO.MachineDAO;
import DAO.SiteDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


import javax.servlet.ServletContext;

import enums.MachineType;
import enums.MaintenanceStatus;
import enums.OperatingStatus;


public class Machine implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6925743645000772497L;
	
	private int id_machine;
	private OperatingStatus status;
	private MachineType typeMachine;
	private Site site;
	private List<Zone> zones;
	private List<Maintenance> maintenances;
	private int idMaintenance;

	private ServletContext servletContext;
	
	
	public Machine() {
		super();
		// TODO Auto-gene rated constructor stub
		this.maintenances = new ArrayList<>();
	}


	public Machine(int idM,OperatingStatus status, MachineType typeMachine, Site site, List<Zone> zones,
			int id
			
			) throws Exception {
		super();
		this.id_machine = idM;
		this.status = status;
		this.typeMachine = typeMachine;
		this.site = site;
		this.zones = zones;
		this.maintenances = new ArrayList<>();
		this.idMaintenance=id;
		
	}
	
	public Machine(int machineId, OperatingStatus status2, MachineType type, Zone selectedZone, Site site2) {
	    this.id_machine = machineId;
	    this.status = status2;
	    this.typeMachine = type;
	    this.site = site2;
	    this.zones = new ArrayList<>();  
	    this.zones.add(selectedZone);
	    this.maintenances = new ArrayList<>();
	}



	public void addMaintenance(Maintenance m) throws Exception {
    	if(m!=null && !maintenances.contains(m)) {
    		maintenances.add(m);
    	}else{
    		throw new Exception("error add maintenance");
    	}
    }


	public int getId_machine() {
		return id_machine;
	}


	public void setId_machine(int id_machine) {
		this.id_machine = id_machine;
	}


	public OperatingStatus getStatus() {
		return status;
	}


	public void setStatus(OperatingStatus status) {
		this.status = status;
	}


	
	public int getIdMaintenance() {
		return idMaintenance;
	}


	public void setIdMaintenance(int idMaintenance) {
		this.idMaintenance = idMaintenance;
	}


	public MachineType getTypeMachine() {
		return typeMachine;
	}


	public void setTypeMachine(MachineType typeMachine) {
		this.typeMachine = typeMachine;
	}


	public Site getSite() {
		return site;
	}


	public void setSite(Site site) {
		this.site = site;
	}


	public List<Zone> getZones() {
		return zones;
	}


	public void setZones(List<Zone> zones) {
		this.zones = zones;
	}


	public List<Maintenance> getMaintenances() {
		return maintenances;
	}


	public void setMaintenances(List<Maintenance> maintenances) {
		this.maintenances = maintenances;
	}
	
    public void setServletContext(ServletContext servletContext) {
        this.servletContext = servletContext;
    }

    public ServletContext getServletContext() {
        return servletContext;
    }

    public static List<Machine> getAllMachines() throws Exception {
    	MachineDAO machineDAO = new MachineDAO();
        return machineDAO.getAllMachinesWithDetails();
    }
    public static List<Machine> MachineZone() throws Exception {
    	MachineDAO machineDAO = new MachineDAO();
        return machineDAO.MachineZone();
    }
    public static boolean ModifyMachine(int machineId, String status, String type, int zoneId) throws Exception {
    	System.out.println("dans modify machine de machine");
        MachineDAO machineDAO = new MachineDAO();
        return machineDAO.ModifyMachine(machineId, status, type, zoneId);
    }
	public static boolean deleteMachine(int machineId) throws Exception {
	    MachineDAO machineDAO = new MachineDAO();
	    return machineDAO.deleteMachine(machineId);
	}
	public static boolean Associer(int machineId, int zoneId) throws Exception {
	    MachineDAO machineDAO = new MachineDAO();
	    return machineDAO.associerMachine(machineId,zoneId);
	}

	public static Machine addMachine(OperatingStatus status,MachineType type,Site site,Zone selectedZone) throws Exception {
		MachineDAO machineDAO = new MachineDAO();
        return machineDAO.addMachine(status, type, site,selectedZone); 
    }
	public static List<Machine> getMachinesMaintenances() throws Exception {
    	MachineDAO machineDAO = new MachineDAO();
        return machineDAO.getMachinesMaintenances();
    }

	@Override
	public String toString() {
		return "Machine [status=" + status + ", typeMachine=" + typeMachine + ", site=" + site + ", zones=" + zones
				+ ", maintenances=" + maintenances + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(idMaintenance, maintenances, site, status, typeMachine, zones);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Machine other = (Machine) obj;
		return idMaintenance == other.idMaintenance && Objects.equals(maintenances, other.maintenances)
				&& Objects.equals(site, other.site) && status == other.status && typeMachine == other.typeMachine
				&& Objects.equals(zones, other.zones);
	}
	
	
	
	

	
}
