package models;

public class Skill {
    private Long id;
    private String name;
    private String iconPath;
    private int percentage;

    public Skill() {
    }

    public Skill(Long id, String name, String iconPath, int percentage) {
        this.id = id;
        this.name = name;
        this.iconPath = iconPath;
        this.percentage = percentage;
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

    public String getIconPath() {
        return iconPath;
    }

    public void setIconPath(String iconPath) {
        this.iconPath = iconPath;
    }

    public int getPercentage() {
        return percentage;
    }

    public void setPercentage(int percentage) {
        this.percentage = percentage;
    }
}