package models;

public class Project {
    private Long id;
    private String name;
    private String tech;
    private String description;
    private String image;
    private String github;

    public Project() {
    }

    public Project(Long id, String name, String tech, String description, String image, String github) {
        this.id = id;
        this.name = name;
        this.tech = tech;
        this.description = description;
        this.image = image;
        this.github = github;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }
}