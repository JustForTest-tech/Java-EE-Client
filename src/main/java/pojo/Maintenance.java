package pojo;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import DAO.MachineDAO;
import DAO.MaintenanceDAO;
import DAO.SiteDAO;
import enums.MaintenanceStatus;


public class Maintenance implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7739924453001301098L;
	
	private MaintenanceStatus status;
	private Date date;
	private String rapport;
	private int duration;
	private MaintenanceManager manager;
	private List<Workers> workers;
	private Machine machine;
	private int idMaintenance;
	public Maintenance() {
		super();
		// TODO Auto-generated constructor stub
		this.workers = new ArrayList<>();
	}
	public Maintenance(MaintenanceStatus status, Date date, String rapport, int duration, MaintenanceManager manager,
			List<Workers> workers, Machine machine, int idMaintenance) {
		super();
		this.status = status;
		this.date = date;
		this.rapport = rapport;
		this.duration = duration;
		this.manager = manager;
		this.workers = workers;
		this.machine = machine;
		this.idMaintenance = idMaintenance;
	}
	public MaintenanceStatus getStatus() {
		return status;
	}
	public void setStatus(MaintenanceStatus status) {
		this.status = status;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getRapport() {
		return rapport;
	}
	public void setRapport(String rapport) {
		this.rapport = rapport;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public MaintenanceManager getManager() {
		return manager;
	}
	public void setManager(MaintenanceManager manager) {
		this.manager = manager;
	}
	public List<Workers> getWorkers() {
		return workers;
	}
	public void setWorkers(List<Workers> workers) {
		this.workers = workers;
	}
	public Machine getMachine() {
		return machine;
	}
	public void setMachine(Machine machine) {
		this.machine = machine;
	}
	public int getIdMaintenance() {
		return idMaintenance;
	}
	public void setIdMaintenance(int idMaintenance) {
		this.idMaintenance = idMaintenance;
	}
	public static List<Maintenance> getAllMachines() throws Exception {
    	MaintenanceDAO maintenanceDAO = new MaintenanceDAO();
        return maintenanceDAO.getAllMaintenances();
    }
	@Override
	public String toString() {
		return "Maintenance [status=" + status + ", date=" + date + ", rapport=" + rapport + ", duration=" + duration
				+ ", manager=" + manager + ", workers=" + workers + ", machine=" + machine + ", idMaintenance="
				+ idMaintenance + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(date, duration, idMaintenance, machine, manager, rapport, status, workers);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Maintenance other = (Maintenance) obj;
		return Objects.equals(date, other.date) && duration == other.duration && idMaintenance == other.idMaintenance
				&& Objects.equals(machine, other.machine) && Objects.equals(manager, other.manager)
				&& Objects.equals(rapport, other.rapport) && status == other.status
				&& Objects.equals(workers, other.workers);
	}
	
	public static List<Maintenance> getMaintenancesForWorker(int idWorker) throws Exception {
		MaintenanceDAO maintenanceDAO = new MaintenanceDAO();
        return maintenanceDAO.getMaintenancesForWorker(idWorker); 
    }
	public boolean updateMaintenance(String rapport, int duration) throws Exception {
		MaintenanceDAO maintenanceDAO = new MaintenanceDAO();
        return maintenanceDAO.updateMaintenance(this.idMaintenance,rapport,duration); 
    }
	public static boolean addMaintenance(Date D, int MachineID, List<Integer> workersIds, int manager) {
        System.out.println("Dans addMaintenance de Maintenance");
        System.out.println("Date : " + D);
        System.out.println("MachineID : " + MachineID);
        System.out.println("manager : "+ manager);

        System.out.println("Liste des ID des travailleurs : ");
        for (Integer workerId : workersIds) {
            System.out.println(workerId);
        }

        MaintenanceDAO maintenanceDAO = new MaintenanceDAO();
        return maintenanceDAO.addMaintenance(D, MachineID, workersIds,manager);
    }
    public static List<Maintenance> GetMaintenanceByUserID(int usersID) {
        System.out.println("Dans GetMaintenanceByUserID de Maintenance");
        System.out.println("usersID : " + usersID);
        System.out.println("Liste des ID des travailleurs : ");
        MaintenanceDAO maintenanceDAO = new MaintenanceDAO();
        return maintenanceDAO.GetMaintenanceByUserID(usersID);
    }
    public static boolean updateStatus(int maintenanceId,String status) {
        System.out.println("Dans updateStatus de Maintenance");
        System.out.println("maintenanceId : " + maintenanceId);
        System.out.println("status : " + status);
        MaintenanceDAO maintenanceDAO = new MaintenanceDAO();
        return maintenanceDAO.updateStatus(maintenanceId, status);
    }
	
	
	
	
	

	
}
