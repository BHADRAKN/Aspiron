package model;

public class EmployerProfile {
    private int id;
    private int userId;
    private String companyName;
    private String logoUrl;
    private String industry;
    private String address;
    private String city;
    private String pincode;
    private String contactEmail;
    private String contactPhone;

    // No-arg constructor (important for DAO mapping)
    public EmployerProfile() {}

    // Full constructor
    public EmployerProfile(int id, int userId, String companyName, String logoUrl, String industry,
                           String address, String city, String pincode, String contactEmail, String contactPhone) {
        this.id = id;
        this.userId = userId;
        this.companyName = companyName;
        this.logoUrl = logoUrl;
        this.industry = industry;
        this.address = address;
        this.city = city;
        this.pincode = pincode;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
    }

    // Convenience constructor (when creating new profiles before DB assigns id)
    public EmployerProfile(int userId, String companyName, String logoUrl, String industry,
                           String address, String city, String pincode, String contactEmail, String contactPhone) {
        this(0, userId, companyName, logoUrl, industry, address, city, pincode, contactEmail, contactPhone);
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    @Override
    public String toString() {
        return "EmployerProfile{" +
                "id=" + id +
                ", userId=" + userId +
                ", companyName='" + companyName + '\'' +
                ", logoUrl='" + logoUrl + '\'' +
                ", industry='" + industry + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", pincode='" + pincode + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                ", contactPhone='" + contactPhone + '\'' +
                '}';
    }
}
