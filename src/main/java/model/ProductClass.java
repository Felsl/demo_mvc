package model;

public class ProductClass {
    private int productID;
    private String proName;
    private int oder;
    private boolean isActive;

    // Getters & Setters
    public int getProductID() { return productID; }
    public void setProductID(int productID) { this.productID = productID; }

    public String getProName() { return proName; }
    public void setProName(String proName) { this.proName = proName; }

    public int getOder() { return oder; }
    public void setOder(int oder) { this.oder = oder; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean isActive) { this.isActive = isActive; }
	public ProductClass(int productID, String proName, int oder, boolean isActive) {
		super();
		this.productID = productID;
		this.proName = proName;
		this.oder = oder;
		this.isActive = isActive;
	}
	public ProductClass() {
		super();
	}
    
    
}
