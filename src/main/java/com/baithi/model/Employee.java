package com.baithi.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Employee extends User {
    private String proSkill;

    @Override
    public String toString() {
        return "Employee [id=" + getId()
                + ", fullName=" + getFullName()
                + ", email=" + getEmail()
                + ", proSkill=" + proSkill
                + ", projectId=" + getProjectId()
                + ", role=" + getRole() + "]";
    }
}
