package api.payload;

public class ordersPOJO {
	
	private int id=0;
	private int petID=0;
	private int quality=0;
	private String shipDate;
	private String status;
	private boolean comlpete;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPetID() {
		return petID;
	}
	public void setPetID(int petID) {
		this.petID = petID;
	}
	public int getQuality() {
		return quality;
	}
	public void setQuality(int quality) {
		this.quality = quality;
	}
	public String getShipDate() {
		return shipDate;
	}
	public void setShipDate(String shipDate) {
		this.shipDate = shipDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public boolean isComlpete() {
		return comlpete;
	}
	public void setComlpete(boolean comlpete) {
		this.comlpete = comlpete;
	}
	
}
