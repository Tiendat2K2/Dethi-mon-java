package com.baithi.model;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class Manager extends User {
    private int expInYear;
    @Override
    public String toString() {
        return "Manager [id=" + getId()
                + ", fullName=" + getFullName()
                + ", email=" + getEmail()
                + ", expInYear=" + expInYear
                + ", projectId=" + getProjectId()
                + ", role=" + getRole() + "]";
    }
}
