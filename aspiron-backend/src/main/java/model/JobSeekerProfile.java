package model;

public class JobSeekerProfile {
    private int id;
    private int userId;
    private int age;
    private String education;
    private String skills;
    private String resumeUrl;
    private String portfolioLinks;
    private String city;
    private String area;
    private String pincode;
    private String shiftTiming;
    private boolean weekendAvailability;
    private String workType;
    private String jobType;

    // No-arg constructor (required by DAO.extractProfile)
    public JobSeekerProfile() {}

    // Full constructor (from DB)
    public JobSeekerProfile(int id, int userId, int age, String education, String skills,
                            String resumeUrl, String portfolioLinks, String city, String area,
                            String pincode, String shiftTiming, boolean weekendAvailability,
                            String workType, String jobType) {
        this.id = id;
        this.userId = userId;
        this.age = age;
        this.education = education;
        this.skills = skills;
        this.resumeUrl = resumeUrl;
        this.portfolioLinks = portfolioLinks;
        this.city = city;
        this.area = area;
        this.pincode = pincode;
        this.shiftTiming = shiftTiming;
        this.weekendAvailability = weekendAvailability;
        this.workType = workType;
        this.jobType = jobType;
    }

    // Convenience constructor (for creating new profiles before DB assigns id)
    public JobSeekerProfile(int userId, int age, String education, String skills,
                            String resumeUrl, String portfolioLinks, String city, String area,
                            String pincode, String shiftTiming, boolean weekendAvailability,
                            String workType, String jobType) {
        this(0, userId, age, education, skills, resumeUrl, portfolioLinks, city, area,
             pincode, shiftTiming, weekendAvailability, workType, jobType);
    }

    // Getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getAge() { return age; }
    public String getEducation() { return education; }
    public String getSkills() { return skills; }
    public String getResumeUrl() { return resumeUrl; }
    public String getPortfolioLinks() { return portfolioLinks; }
    public String getCity() { return city; }
    public String getArea() { return area; }
    public String getPincode() { return pincode; }
    public String getShiftTiming() { return shiftTiming; }
    public boolean isWeekendAvailability() { return weekendAvailability; }
    public String getWorkType() { return workType; }
    public String getJobType() { return jobType; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setAge(int age) { this.age = age; }
    public void setEducation(String education) { this.education = education; }
    public void setSkills(String skills) { this.skills = skills; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }
    public void setPortfolioLinks(String portfolioLinks) { this.portfolioLinks = portfolioLinks; }
    public void setCity(String city) { this.city = city; }
    public void setArea(String area) { this.area = area; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public void setShiftTiming(String shiftTiming) { this.shiftTiming = shiftTiming; }
    public void setWeekendAvailability(boolean weekendAvailability) { this.weekendAvailability = weekendAvailability; }
    public void setWorkType(String workType) { this.workType = workType; }
    public void setJobType(String jobType) { this.jobType = jobType; }

    @Override
    public String toString() {
        return "JobSeekerProfile{" +
                "id=" + id +
                ", userId=" + userId +
                ", age=" + age +
                ", education='" + education + '\'' +
                ", skills='" + skills + '\'' +
                ", resumeUrl='" + resumeUrl + '\'' +
                ", portfolioLinks='" + portfolioLinks + '\'' +
                ", city='" + city + '\'' +
                ", area='" + area + '\'' +
                ", pincode='" + pincode + '\'' +
                ", shiftTiming='" + shiftTiming + '\'' +
                ", weekendAvailability=" + weekendAvailability +
                ", workType='" + workType + '\'' +
                ", jobType='" + jobType + '\'' +
                '}';
    }
}
