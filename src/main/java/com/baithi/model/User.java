package com.baithi.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class User {
    private Integer id;
    private String fullName;
    private String email;
    private String password;
    private String role;
    private Integer projectId;
}
