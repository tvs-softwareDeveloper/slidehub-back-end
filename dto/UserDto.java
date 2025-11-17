package dto;

import domain.User;

public class UserDto {
    private Integer id;
    private String username;
    private String email;
    private String password;
    private String role;
    private Integer educationId;

    public UserDto() {}

    public UserDto(User user) {
        if (user != null) {
            this.id = user.getId();
            this.username = user.getUsername();
            this.email = user.getEmail();
            this.role = user.getRole();

            if (user.getParentEducation() != null) {
                this.educationId = user.getParentEducation().getId();
            } else {
                this.educationId = null;
            }
        }
    }

    public UserDto(User user, boolean includePassword) {
        if (user != null) {
            this.id = user.getId();
            this.username = user.getUsername();
            this.email = user.getEmail();

            if (includePassword) {
                this.password = user.getPassword();
            }

            this.role = user.getRole();

            if (user.getParentEducation() != null) {
                this.educationId = user.getParentEducation().getId();
            } else {
                this.educationId = null;
            }
        }
    }

    // Getters en setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getEducationId() {
        return educationId;
    }

    public void setEducationId(Integer educationId) {
        this.educationId = educationId;
    }
}
